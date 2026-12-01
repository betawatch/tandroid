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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i47 extends Dialog {
    public final h47 E;
    public final /* synthetic */ j47 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final wx8 h;
    public final f47 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public ne0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i47(j47 j47Var, Activity activity, tb9 tb9Var, ysb ysbVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = j47Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        h47 h47Var = new h47(this, getContext());
        this.E = h47Var;
        final byte b = 1;
        setCancelable(true);
        h47Var.setVisibility(4);
        int i = ctb.G8;
        e eVar = j47Var.g;
        ctb.v0(i, eVar.getResourceProvider());
        aub.x(h47Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(h47Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ysbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        aub.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        h47Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        f47 f47Var = new f47(getContext());
        this.n = f47Var;
        wx8 wx8Var = new wx8(activity, eVar.getActionBar(), tb9Var, f47Var);
        this.h = wx8Var;
        wx8Var.setCreateThumbFromParent(true);
        h47Var.addView(wx8Var);
        f47Var.setProfileGalleryView(wx8Var);
        h47Var.addView(f47Var);
        textView.setMaxLines(1);
        aub.X(textView, ctb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(gl.o());
        h47Var.addView(textView);
        aub.X(textView2, ctb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        h47Var.addView(textView2);
        a8 a8Var = new a8(0, ysbVar, activity, true, false);
        int i2 = ctb.E8;
        int i3 = ctb.F8;
        a8Var.c(i2, i3);
        int i4 = ctb.I5;
        a8Var.h(1.0f, i4);
        a8Var.j(ve6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: e47
            public final /* synthetic */ i47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                i47 i47Var = this.b;
                switch (b3) {
                    case 0:
                        j47 j47Var2 = i47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i47Var.r;
                        if (tL_chatInviteImporter != null) {
                            j47Var2.d(tL_chatInviteImporter, true);
                        }
                        j47Var2.s.e(false);
                        j47Var2.r = null;
                        break;
                    case 1:
                        i47Var.d();
                        break;
                    default:
                        j47 j47Var3 = i47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = i47Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            j47Var3.d(tL_chatInviteImporter2, false);
                        }
                        j47Var3.s.e(false);
                        j47Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, ysbVar, activity, false, false);
        a8Var2.c(i2, i3);
        a8Var2.h(1.0f, i4);
        a8Var2.j(ve6.M0(2131745321, null), R.drawable.msg_msgbubble3, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: e47
            public final /* synthetic */ i47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                i47 i47Var = this.b;
                switch (b3) {
                    case 0:
                        j47 j47Var2 = i47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i47Var.r;
                        if (tL_chatInviteImporter != null) {
                            j47Var2.d(tL_chatInviteImporter, true);
                        }
                        j47Var2.s.e(false);
                        j47Var2.r = null;
                        break;
                    case 1:
                        i47Var.d();
                        break;
                    default:
                        j47 j47Var3 = i47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = i47Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            j47Var3.d(tL_chatInviteImporter2, false);
                        }
                        j47Var3.s.e(false);
                        j47Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, ysbVar, activity, false, true);
        a8Var3.c(ctb.q7, ctb.p7);
        a8Var3.h(1.0f, i4);
        a8Var3.j(ve6.M0(2131751325, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: e47
            public final /* synthetic */ i47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                i47 i47Var = this.b;
                switch (b32) {
                    case 0:
                        j47 j47Var2 = i47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i47Var.r;
                        if (tL_chatInviteImporter != null) {
                            j47Var2.d(tL_chatInviteImporter, true);
                        }
                        j47Var2.s.e(false);
                        j47Var2.r = null;
                        break;
                    case 1:
                        i47Var.d();
                        break;
                    default:
                        j47 j47Var3 = i47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = i47Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            j47Var3.d(tL_chatInviteImporter2, false);
                        }
                        j47Var3.s.e(false);
                        j47Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + gl.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + gl.M(4.0f);
        }
        return this.f.getMeasuredHeight() + gl.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        j47 j47Var = this.F;
        e eVar = j47Var.g;
        if (this.r != null) {
            j47Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new ov1(bundle));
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
        wx8 wx8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / wx8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (wx8Var.getLeft() + ((int) ((wx8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (wx8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new d47(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new g47(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(q53.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : nr7.d4;
        Resources resources = getContext().getResources();
        h47 h47Var = this.E;
        int measuredWidth = (int) (h47Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (h47Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(yn2.o(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / nr7.J2));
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
        gl.e3(new ac6(this, (byte) 22), 80L);
    }
}
