// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b37 extends Dialog {
    public final a37 E;
    public final /* synthetic */ c37 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final tv8 h;
    public final y27 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public df0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b37(c37 c37Var, Activity activity, u99 u99Var, wqb wqbVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = c37Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        a37 a37Var = new a37(this, getContext());
        this.E = a37Var;
        final byte b = 1;
        setCancelable(true);
        a37Var.setVisibility(4);
        int i = brb.G8;
        e eVar = c37Var.g;
        brb.v0(i, eVar.getResourceProvider());
        asb.x(a37Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(a37Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, wqbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        asb.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a37Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        y27 y27Var = new y27(getContext());
        this.n = y27Var;
        tv8 tv8Var = new tv8(activity, eVar.getActionBar(), u99Var, y27Var);
        this.h = tv8Var;
        tv8Var.setCreateThumbFromParent(true);
        a37Var.addView(tv8Var);
        y27Var.setProfileGalleryView(tv8Var);
        a37Var.addView(y27Var);
        textView.setMaxLines(1);
        asb.X(textView, brb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(hm.o());
        a37Var.addView(textView);
        asb.X(textView2, brb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        a37Var.addView(textView2);
        a8 a8Var = new a8(0, wqbVar, activity, true, false);
        int i2 = brb.E8;
        int i3 = brb.F8;
        a8Var.c(i2, i3);
        int i4 = brb.I5;
        a8Var.h(1.0f, i4);
        a8Var.j(nd6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: x27
            public final /* synthetic */ b37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b37 b37Var = this.b;
                switch (b3) {
                    case 0:
                        c37 c37Var2 = b37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b37Var.r;
                        if (tL_chatInviteImporter != null) {
                            c37Var2.d(tL_chatInviteImporter, true);
                        }
                        c37Var2.s.e(false);
                        c37Var2.r = null;
                        break;
                    case 1:
                        b37Var.d();
                        break;
                    default:
                        c37 c37Var3 = b37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b37Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            c37Var3.d(tL_chatInviteImporter2, false);
                        }
                        c37Var3.s.e(false);
                        c37Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, wqbVar, activity, false, false);
        a8Var2.c(i2, i3);
        a8Var2.h(1.0f, i4);
        a8Var2.j(nd6.M0(2131745297, null), R.drawable.msg_msgbubble3, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: x27
            public final /* synthetic */ b37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                b37 b37Var = this.b;
                switch (b3) {
                    case 0:
                        c37 c37Var2 = b37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b37Var.r;
                        if (tL_chatInviteImporter != null) {
                            c37Var2.d(tL_chatInviteImporter, true);
                        }
                        c37Var2.s.e(false);
                        c37Var2.r = null;
                        break;
                    case 1:
                        b37Var.d();
                        break;
                    default:
                        c37 c37Var3 = b37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b37Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            c37Var3.d(tL_chatInviteImporter2, false);
                        }
                        c37Var3.s.e(false);
                        c37Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, wqbVar, activity, false, true);
        a8Var3.c(brb.q7, brb.p7);
        a8Var3.h(1.0f, i4);
        a8Var3.j(nd6.M0(2131751301, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: x27
            public final /* synthetic */ b37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                b37 b37Var = this.b;
                switch (b32) {
                    case 0:
                        c37 c37Var2 = b37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b37Var.r;
                        if (tL_chatInviteImporter != null) {
                            c37Var2.d(tL_chatInviteImporter, true);
                        }
                        c37Var2.s.e(false);
                        c37Var2.r = null;
                        break;
                    case 1:
                        b37Var.d();
                        break;
                    default:
                        c37 c37Var3 = b37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b37Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            c37Var3.d(tL_chatInviteImporter2, false);
                        }
                        c37Var3.s.e(false);
                        c37Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + hm.L(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + hm.L(4.0f);
        }
        return this.f.getMeasuredHeight() + hm.L(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        c37 c37Var = this.F;
        e eVar = c37Var.g;
        if (this.r != null) {
            c37Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new zv1(bundle));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        e(false);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int[] iArr = new int[2];
        this.w.getLocationOnScreen(iArr);
        float f = 1.0f;
        tv8 tv8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / tv8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (tv8Var.getLeft() + ((int) ((tv8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (tv8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new w27(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new z27(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(r53.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : op7.d4;
        Resources resources = getContext().getResources();
        a37 a37Var = this.E;
        int measuredWidth = (int) (a37Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (a37Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(co2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / op7.J2));
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, createBitmap);
        this.x = bitmapDrawable2;
        bitmapDrawable2.setAlpha(alpha);
        getWindow().setBackgroundDrawable(this.x);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setWindowAnimations(R.style.DialogNoAnimation);
        setContentView(this.E, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.gravity = 51;
        attributes.flags = i | (-2147417856);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        hm.d3(new z76(this, (byte) 24), 80L);
    }
}
