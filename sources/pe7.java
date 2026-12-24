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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pe7 extends Dialog {
    public final oe7 H;
    public final /* synthetic */ qe7 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final pa9 h;
    public final me7 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public yg0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe7(qe7 qe7Var, Activity activity, uo9 uo9Var, h8c h8cVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.I = qe7Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        oe7 oe7Var = new oe7(this, getContext());
        this.H = oe7Var;
        final byte b = 1;
        setCancelable(true);
        oe7Var.setVisibility(4);
        int i = l8c.A8;
        e eVar = qe7Var.g;
        l8c.u0(i, eVar.getResourceProvider());
        n9c.x(oe7Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(oe7Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, h8cVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        n9c.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        oe7Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        me7 me7Var = new me7(getContext());
        this.n = me7Var;
        pa9 pa9Var = new pa9(activity, eVar.getActionBar(), uo9Var, me7Var);
        this.h = pa9Var;
        pa9Var.setCreateThumbFromParent(true);
        oe7Var.addView(pa9Var);
        me7Var.setProfileGalleryView(pa9Var);
        oe7Var.addView(me7Var);
        textView.setMaxLines(1);
        n9c.X(textView, l8c.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(cn.o());
        oe7Var.addView(textView);
        n9c.X(textView2, l8c.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        oe7Var.addView(textView2);
        c8 c8Var = new c8(0, h8cVar, activity, true, false);
        int i2 = l8c.y8;
        int i3 = l8c.z8;
        c8Var.c(i2, i3);
        int i4 = l8c.C5;
        c8Var.i(1.0f, i4);
        c8Var.k(xo6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: le7
            public final /* synthetic */ pe7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                pe7 pe7Var = this.b;
                switch (b3) {
                    case 0:
                        qe7 qe7Var2 = pe7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = pe7Var.r;
                        if (tL_chatInviteImporter != null) {
                            qe7Var2.d(tL_chatInviteImporter, true);
                        }
                        qe7Var2.s.e(false);
                        qe7Var2.r = null;
                        break;
                    case 1:
                        pe7Var.d();
                        break;
                    default:
                        qe7 qe7Var3 = pe7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = pe7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            qe7Var3.d(tL_chatInviteImporter2, false);
                        }
                        qe7Var3.s.e(false);
                        qe7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, h8cVar, activity, false, false);
        c8Var2.c(i2, i3);
        c8Var2.i(1.0f, i4);
        c8Var2.k(xo6.M0(2131745154, null), R.drawable.msg_msgbubble3, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: le7
            public final /* synthetic */ pe7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pe7 pe7Var = this.b;
                switch (b3) {
                    case 0:
                        qe7 qe7Var2 = pe7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = pe7Var.r;
                        if (tL_chatInviteImporter != null) {
                            qe7Var2.d(tL_chatInviteImporter, true);
                        }
                        qe7Var2.s.e(false);
                        qe7Var2.r = null;
                        break;
                    case 1:
                        pe7Var.d();
                        break;
                    default:
                        qe7 qe7Var3 = pe7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = pe7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            qe7Var3.d(tL_chatInviteImporter2, false);
                        }
                        qe7Var3.s.e(false);
                        qe7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, h8cVar, activity, false, true);
        c8Var3.c(l8c.k7, l8c.j7);
        c8Var3.i(1.0f, i4);
        c8Var3.k(xo6.M0(2131751291, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: le7
            public final /* synthetic */ pe7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                pe7 pe7Var = this.b;
                switch (b32) {
                    case 0:
                        qe7 qe7Var2 = pe7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = pe7Var.r;
                        if (tL_chatInviteImporter != null) {
                            qe7Var2.d(tL_chatInviteImporter, true);
                        }
                        qe7Var2.s.e(false);
                        qe7Var2.r = null;
                        break;
                    case 1:
                        pe7Var.d();
                        break;
                    default:
                        qe7 qe7Var3 = pe7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = pe7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            qe7Var3.d(tL_chatInviteImporter2, false);
                        }
                        qe7Var3.s.e(false);
                        qe7Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + cn.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + cn.M(4.0f);
        }
        return this.f.getMeasuredHeight() + cn.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        qe7 qe7Var = this.I;
        e eVar = qe7Var.g;
        if (this.r != null) {
            qe7Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new yx1(bundle));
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
        pa9 pa9Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / pa9Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (pa9Var.getLeft() + ((int) ((pa9Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (pa9Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new ke7(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new ne7(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(m93.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : j38.d4;
        Resources resources = getContext().getResources();
        oe7 oe7Var = this.H;
        int measuredWidth = (int) (oe7Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (oe7Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(or2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / j38.J2));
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
        cn.h3(new j57(this, (byte) 3), 80L);
    }
}
