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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p87 extends Dialog {
    public final o87 H;
    public final /* synthetic */ q87 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final j39 h;
    public final m87 n;
    public myb r;
    public ValueAnimator s;
    public cg0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p87(q87 q87Var, Activity activity, ch9 ch9Var, ule uleVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.I = q87Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        o87 o87Var = new o87(this, getContext());
        this.H = o87Var;
        final byte b = 1;
        setCancelable(true);
        o87Var.setVisibility(4);
        int i = yle.A8;
        e eVar = q87Var.g;
        yle.u0(i, eVar.getResourceProvider());
        ane.x(o87Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(o87Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, uleVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        ane.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        o87Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        m87 m87Var = new m87(getContext());
        this.n = m87Var;
        j39 j39Var = new j39(activity, eVar.getActionBar(), ch9Var, m87Var);
        this.h = j39Var;
        j39Var.setCreateThumbFromParent(true);
        o87Var.addView(j39Var);
        m87Var.setProfileGalleryView(j39Var);
        o87Var.addView(m87Var);
        textView.setMaxLines(1);
        ane.X(textView, yle.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(nm.o());
        o87Var.addView(textView);
        ane.X(textView2, yle.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        o87Var.addView(textView2);
        a8 a8Var = new a8(0, uleVar, activity, true, false);
        int i2 = yle.y8;
        int i3 = yle.z8;
        a8Var.c(i2, i3);
        int i4 = yle.C5;
        a8Var.i(1.0f, i4);
        a8Var.k(fj6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: l87
            public final /* synthetic */ p87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                p87 p87Var = this.b;
                switch (b3) {
                    case 0:
                        q87 q87Var2 = p87Var.I;
                        myb mybVar = p87Var.r;
                        if (mybVar != null) {
                            q87Var2.d(mybVar, true);
                        }
                        q87Var2.s.e(false);
                        q87Var2.r = null;
                        break;
                    case 1:
                        p87Var.d();
                        break;
                    default:
                        q87 q87Var3 = p87Var.I;
                        myb mybVar2 = p87Var.r;
                        if (mybVar2 != null) {
                            q87Var3.d(mybVar2, false);
                        }
                        q87Var3.s.e(false);
                        q87Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, uleVar, activity, false, false);
        a8Var2.c(i2, i3);
        a8Var2.i(1.0f, i4);
        a8Var2.k(fj6.M0(2131745124, null), R.drawable.msg_msgbubble3, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: l87
            public final /* synthetic */ p87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                p87 p87Var = this.b;
                switch (b3) {
                    case 0:
                        q87 q87Var2 = p87Var.I;
                        myb mybVar = p87Var.r;
                        if (mybVar != null) {
                            q87Var2.d(mybVar, true);
                        }
                        q87Var2.s.e(false);
                        q87Var2.r = null;
                        break;
                    case 1:
                        p87Var.d();
                        break;
                    default:
                        q87 q87Var3 = p87Var.I;
                        myb mybVar2 = p87Var.r;
                        if (mybVar2 != null) {
                            q87Var3.d(mybVar2, false);
                        }
                        q87Var3.s.e(false);
                        q87Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, uleVar, activity, false, true);
        a8Var3.c(yle.k7, yle.j7);
        a8Var3.i(1.0f, i4);
        a8Var3.k(fj6.M0(2131751291, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: l87
            public final /* synthetic */ p87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                p87 p87Var = this.b;
                switch (b32) {
                    case 0:
                        q87 q87Var2 = p87Var.I;
                        myb mybVar = p87Var.r;
                        if (mybVar != null) {
                            q87Var2.d(mybVar, true);
                        }
                        q87Var2.s.e(false);
                        q87Var2.r = null;
                        break;
                    case 1:
                        p87Var.d();
                        break;
                    default:
                        q87 q87Var3 = p87Var.I;
                        myb mybVar2 = p87Var.r;
                        if (mybVar2 != null) {
                            q87Var3.d(mybVar2, false);
                        }
                        q87Var3.s.e(false);
                        q87Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + nm.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + nm.M(4.0f);
        }
        return this.f.getMeasuredHeight() + nm.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        q87 q87Var = this.I;
        e eVar = q87Var.g;
        if (this.r != null) {
            q87Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new yv1(bundle));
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
        j39 j39Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / j39Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (j39Var.getLeft() + ((int) ((j39Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (j39Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new k87(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new n87(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(i63.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : ex7.d4;
        Resources resources = getContext().getResources();
        o87 o87Var = this.H;
        int measuredWidth = (int) (o87Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (o87Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(so2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ex7.J2));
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
        nm.i3(new yv6(this, (byte) 7), 80L);
    }
}
