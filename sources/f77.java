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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f77 extends Dialog {
    public final e77 E;
    public final /* synthetic */ g77 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final h29 h;
    public final c77 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public mf0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f77(g77 g77Var, Activity activity, ag9 ag9Var, rxb rxbVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = g77Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        e77 e77Var = new e77(this, getContext());
        this.E = e77Var;
        final byte b = 1;
        setCancelable(true);
        e77Var.setVisibility(4);
        int i = vxb.A8;
        e eVar = g77Var.g;
        vxb.u0(i, eVar.getResourceProvider());
        xyb.x(e77Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(e77Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, rxbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        xyb.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        e77Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        c77 c77Var = new c77(getContext());
        this.n = c77Var;
        h29 h29Var = new h29(activity, eVar.getActionBar(), ag9Var, c77Var);
        this.h = h29Var;
        h29Var.setCreateThumbFromParent(true);
        e77Var.addView(h29Var);
        c77Var.setProfileGalleryView(h29Var);
        e77Var.addView(c77Var);
        textView.setMaxLines(1);
        xyb.X(textView, vxb.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(bm.o());
        e77Var.addView(textView);
        xyb.X(textView2, vxb.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        e77Var.addView(textView2);
        c8 c8Var = new c8(0, rxbVar, activity, true, false);
        int i2 = vxb.y8;
        int i3 = vxb.z8;
        c8Var.c(i2, i3);
        int i4 = vxb.C5;
        c8Var.i(1.0f, i4);
        c8Var.k(fi6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: b77
            public final /* synthetic */ f77 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                f77 f77Var = this.b;
                switch (b3) {
                    case 0:
                        g77 g77Var2 = f77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = f77Var.r;
                        if (tL_chatInviteImporter != null) {
                            g77Var2.d(tL_chatInviteImporter, true);
                        }
                        g77Var2.s.e(false);
                        g77Var2.r = null;
                        break;
                    case 1:
                        f77Var.d();
                        break;
                    default:
                        g77 g77Var3 = f77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = f77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            g77Var3.d(tL_chatInviteImporter2, false);
                        }
                        g77Var3.s.e(false);
                        g77Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, rxbVar, activity, false, false);
        c8Var2.c(i2, i3);
        c8Var2.i(1.0f, i4);
        c8Var2.k(fi6.M0(2131745235, null), R.drawable.msg_msgbubble3, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: b77
            public final /* synthetic */ f77 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                f77 f77Var = this.b;
                switch (b3) {
                    case 0:
                        g77 g77Var2 = f77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = f77Var.r;
                        if (tL_chatInviteImporter != null) {
                            g77Var2.d(tL_chatInviteImporter, true);
                        }
                        g77Var2.s.e(false);
                        g77Var2.r = null;
                        break;
                    case 1:
                        f77Var.d();
                        break;
                    default:
                        g77 g77Var3 = f77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = f77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            g77Var3.d(tL_chatInviteImporter2, false);
                        }
                        g77Var3.s.e(false);
                        g77Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, rxbVar, activity, false, true);
        c8Var3.c(vxb.k7, vxb.j7);
        c8Var3.i(1.0f, i4);
        c8Var3.k(fi6.M0(2131751327, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: b77
            public final /* synthetic */ f77 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                f77 f77Var = this.b;
                switch (b32) {
                    case 0:
                        g77 g77Var2 = f77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = f77Var.r;
                        if (tL_chatInviteImporter != null) {
                            g77Var2.d(tL_chatInviteImporter, true);
                        }
                        g77Var2.s.e(false);
                        g77Var2.r = null;
                        break;
                    case 1:
                        f77Var.d();
                        break;
                    default:
                        g77 g77Var3 = f77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = f77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            g77Var3.d(tL_chatInviteImporter2, false);
                        }
                        g77Var3.s.e(false);
                        g77Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + bm.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + bm.M(4.0f);
        }
        return this.f.getMeasuredHeight() + bm.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        g77 g77Var = this.F;
        e eVar = g77Var.g;
        if (this.r != null) {
            g77Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new gw1(bundle));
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
        h29 h29Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / h29Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (h29Var.getLeft() + ((int) ((h29Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (h29Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new a77(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new d77(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(f73.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : ov7.d4;
        Resources resources = getContext().getResources();
        e77 e77Var = this.E;
        int measuredWidth = (int) (e77Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (e77Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(hp2.o(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ov7.J2));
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
        bm.g3(new d86(this, (byte) 27), 80L);
    }
}
