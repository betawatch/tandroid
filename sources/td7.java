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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class td7 extends Dialog {
    public final sd7 H;
    public final /* synthetic */ ud7 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final m99 h;
    public final qd7 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public vg0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td7(ud7 ud7Var, Activity activity, pn9 pn9Var, bqd bqdVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.I = ud7Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        sd7 sd7Var = new sd7(this, getContext());
        this.H = sd7Var;
        final byte b = 1;
        setCancelable(true);
        sd7Var.setVisibility(4);
        int i = fqd.A8;
        e eVar = ud7Var.g;
        fqd.u0(i, eVar.getResourceProvider());
        hrd.x(sd7Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(sd7Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, bqdVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        hrd.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        sd7Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        qd7 qd7Var = new qd7(getContext());
        this.n = qd7Var;
        m99 m99Var = new m99(activity, eVar.getActionBar(), pn9Var, qd7Var);
        this.h = m99Var;
        m99Var.setCreateThumbFromParent(true);
        sd7Var.addView(m99Var);
        qd7Var.setProfileGalleryView(m99Var);
        sd7Var.addView(qd7Var);
        textView.setMaxLines(1);
        hrd.X(textView, fqd.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(an.o());
        sd7Var.addView(textView);
        hrd.X(textView2, fqd.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        sd7Var.addView(textView2);
        c8 c8Var = new c8(0, bqdVar, activity, true, false);
        int i2 = fqd.y8;
        int i3 = fqd.z8;
        c8Var.c(i2, i3);
        int i4 = fqd.C5;
        c8Var.i(1.0f, i4);
        c8Var.k(oo6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: pd7
            public final /* synthetic */ td7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                td7 td7Var = this.b;
                switch (b3) {
                    case 0:
                        ud7 ud7Var2 = td7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = td7Var.r;
                        if (tL_chatInviteImporter != null) {
                            ud7Var2.d(tL_chatInviteImporter, true);
                        }
                        ud7Var2.s.e(false);
                        ud7Var2.r = null;
                        break;
                    case 1:
                        td7Var.d();
                        break;
                    default:
                        ud7 ud7Var3 = td7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = td7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            ud7Var3.d(tL_chatInviteImporter2, false);
                        }
                        ud7Var3.s.e(false);
                        ud7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, bqdVar, activity, false, false);
        c8Var2.c(i2, i3);
        c8Var2.i(1.0f, i4);
        c8Var2.k(oo6.M0(2131745157, null), R.drawable.msg_msgbubble3, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pd7
            public final /* synthetic */ td7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                td7 td7Var = this.b;
                switch (b3) {
                    case 0:
                        ud7 ud7Var2 = td7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = td7Var.r;
                        if (tL_chatInviteImporter != null) {
                            ud7Var2.d(tL_chatInviteImporter, true);
                        }
                        ud7Var2.s.e(false);
                        ud7Var2.r = null;
                        break;
                    case 1:
                        td7Var.d();
                        break;
                    default:
                        ud7 ud7Var3 = td7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = td7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            ud7Var3.d(tL_chatInviteImporter2, false);
                        }
                        ud7Var3.s.e(false);
                        ud7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, bqdVar, activity, false, true);
        c8Var3.c(fqd.k7, fqd.j7);
        c8Var3.i(1.0f, i4);
        c8Var3.k(oo6.M0(2131751291, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: pd7
            public final /* synthetic */ td7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                td7 td7Var = this.b;
                switch (b32) {
                    case 0:
                        ud7 ud7Var2 = td7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = td7Var.r;
                        if (tL_chatInviteImporter != null) {
                            ud7Var2.d(tL_chatInviteImporter, true);
                        }
                        ud7Var2.s.e(false);
                        ud7Var2.r = null;
                        break;
                    case 1:
                        td7Var.d();
                        break;
                    default:
                        ud7 ud7Var3 = td7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = td7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            ud7Var3.d(tL_chatInviteImporter2, false);
                        }
                        ud7Var3.s.e(false);
                        ud7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + an.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + an.M(4.0f);
        }
        return this.f.getMeasuredHeight() + an.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        ud7 ud7Var = this.I;
        e eVar = ud7Var.g;
        if (this.r != null) {
            ud7Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new qx1(bundle));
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
        m99 m99Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / m99Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (m99Var.getLeft() + ((int) ((m99Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (m99Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new od7(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new rd7(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(c93.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : q28.d4;
        Resources resources = getContext().getResources();
        sd7 sd7Var = this.H;
        int measuredWidth = (int) (sd7Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (sd7Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(fr2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / q28.J2));
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, createBitmap);
        this.x = bitmapDrawable2;
        bitmapDrawable2.setAlpha(alpha);
        getWindow().setBackgroundDrawable(this.x);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setWindowAnimations(R.style.DialogNoAnimation);
        setContentView(this.H, new ViewGroup.LayoutParams(-1, -1));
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
        an.i3(new o47(this, (byte) 3), 80L);
    }
}
