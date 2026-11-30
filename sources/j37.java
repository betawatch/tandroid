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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j37 extends Dialog {
    public final i37 E;
    public final /* synthetic */ k37 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final tw8 h;
    public final g37 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public de0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j37(k37 k37Var, Activity activity, ra9 ra9Var, trb trbVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = k37Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        i37 i37Var = new i37(this, getContext());
        this.E = i37Var;
        final byte b = 1;
        setCancelable(true);
        i37Var.setVisibility(4);
        int i = xrb.G8;
        e eVar = k37Var.g;
        xrb.v0(i, eVar.getResourceProvider());
        vsb.x(i37Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(i37Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, trbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        vsb.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        i37Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        g37 g37Var = new g37(getContext());
        this.n = g37Var;
        tw8 tw8Var = new tw8(activity, eVar.getActionBar(), ra9Var, g37Var);
        this.h = tw8Var;
        tw8Var.setCreateThumbFromParent(true);
        i37Var.addView(tw8Var);
        g37Var.setProfileGalleryView(tw8Var);
        i37Var.addView(g37Var);
        textView.setMaxLines(1);
        vsb.X(textView, xrb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(hl.o());
        i37Var.addView(textView);
        vsb.X(textView2, xrb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        i37Var.addView(textView2);
        a8 a8Var = new a8(0, trbVar, activity, true, false);
        int i2 = xrb.E8;
        int i3 = xrb.F8;
        a8Var.c(i2, i3);
        int i4 = xrb.I5;
        a8Var.h(1.0f, i4);
        a8Var.j(xd6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: f37
            public final /* synthetic */ j37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                j37 j37Var = this.b;
                switch (b3) {
                    case 0:
                        k37 k37Var2 = j37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j37Var.r;
                        if (tL_chatInviteImporter != null) {
                            k37Var2.d(tL_chatInviteImporter, true);
                        }
                        k37Var2.s.e(false);
                        k37Var2.r = null;
                        break;
                    case 1:
                        j37Var.d();
                        break;
                    default:
                        k37 k37Var3 = j37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = j37Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            k37Var3.d(tL_chatInviteImporter2, false);
                        }
                        k37Var3.s.e(false);
                        k37Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, trbVar, activity, false, false);
        a8Var2.c(i2, i3);
        a8Var2.h(1.0f, i4);
        a8Var2.j(xd6.M0(2131745321, null), R.drawable.msg_msgbubble3, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: f37
            public final /* synthetic */ j37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                j37 j37Var = this.b;
                switch (b3) {
                    case 0:
                        k37 k37Var2 = j37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j37Var.r;
                        if (tL_chatInviteImporter != null) {
                            k37Var2.d(tL_chatInviteImporter, true);
                        }
                        k37Var2.s.e(false);
                        k37Var2.r = null;
                        break;
                    case 1:
                        j37Var.d();
                        break;
                    default:
                        k37 k37Var3 = j37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = j37Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            k37Var3.d(tL_chatInviteImporter2, false);
                        }
                        k37Var3.s.e(false);
                        k37Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, trbVar, activity, false, true);
        a8Var3.c(xrb.q7, xrb.p7);
        a8Var3.h(1.0f, i4);
        a8Var3.j(xd6.M0(2131751325, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: f37
            public final /* synthetic */ j37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                j37 j37Var = this.b;
                switch (b32) {
                    case 0:
                        k37 k37Var2 = j37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j37Var.r;
                        if (tL_chatInviteImporter != null) {
                            k37Var2.d(tL_chatInviteImporter, true);
                        }
                        k37Var2.s.e(false);
                        k37Var2.r = null;
                        break;
                    case 1:
                        j37Var.d();
                        break;
                    default:
                        k37 k37Var3 = j37Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = j37Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            k37Var3.d(tL_chatInviteImporter2, false);
                        }
                        k37Var3.s.e(false);
                        k37Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + hl.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + hl.M(4.0f);
        }
        return this.f.getMeasuredHeight() + hl.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        k37 k37Var = this.F;
        e eVar = k37Var.g;
        if (this.r != null) {
            k37Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new cv1(bundle));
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
        tw8 tw8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / tw8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (tw8Var.getLeft() + ((int) ((tw8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (tw8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new e37(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new h37(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(v43.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : lq7.d4;
        Resources resources = getContext().getResources();
        i37 i37Var = this.E;
        int measuredWidth = (int) (i37Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (i37Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(fn2.o(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / lq7.J2));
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
        hl.e3(new hb6(this, (byte) 21), 80L);
    }
}
