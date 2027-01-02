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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j27 extends Dialog {
    public final i27 H;
    public final /* synthetic */ a27 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final wu8 h;
    public final g27 n;
    public inb r;
    public ValueAnimator s;
    public vf0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j27(a27 a27Var, Activity activity, a89 a89Var, ave aveVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.I = a27Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        i27 i27Var = new i27(this, getContext());
        this.H = i27Var;
        final byte b = 1;
        setCancelable(true);
        i27Var.setVisibility(4);
        int i = eve.A8;
        e eVar = a27Var.g;
        eve.u0(i, eVar.getResourceProvider());
        fwe.x(i27Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(i27Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, aveVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        fwe.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        i27Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        g27 g27Var = new g27(getContext());
        this.n = g27Var;
        wu8 wu8Var = new wu8(activity, eVar.getActionBar(), a89Var, g27Var);
        this.h = wu8Var;
        wu8Var.setCreateThumbFromParent(true);
        i27Var.addView(wu8Var);
        g27Var.setProfileGalleryView(wu8Var);
        i27Var.addView(g27Var);
        textView.setMaxLines(1);
        fwe.X(textView, eve.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(pm.o());
        i27Var.addView(textView);
        fwe.X(textView2, eve.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        i27Var.addView(textView2);
        c8 c8Var = new c8(0, aveVar, activity, true, false);
        int i2 = eve.y8;
        int i3 = eve.z8;
        c8Var.c(i2, i3);
        int i4 = eve.C5;
        c8Var.i(1.0f, i4);
        c8Var.k(md6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: f27
            public final /* synthetic */ j27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                j27 j27Var = this.b;
                switch (b3) {
                    case 0:
                        a27 a27Var2 = j27Var.I;
                        inb inbVar = j27Var.r;
                        if (inbVar != null) {
                            a27Var2.d(inbVar, true);
                        }
                        a27Var2.s.e(false);
                        a27Var2.r = null;
                        break;
                    case 1:
                        j27Var.d();
                        break;
                    default:
                        a27 a27Var3 = j27Var.I;
                        inb inbVar2 = j27Var.r;
                        if (inbVar2 != null) {
                            a27Var3.d(inbVar2, false);
                        }
                        a27Var3.s.e(false);
                        a27Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, aveVar, activity, false, false);
        c8Var2.c(i2, i3);
        c8Var2.i(1.0f, i4);
        c8Var2.k(md6.M0(2131745124, null), R.drawable.msg_msgbubble3, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: f27
            public final /* synthetic */ j27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                j27 j27Var = this.b;
                switch (b3) {
                    case 0:
                        a27 a27Var2 = j27Var.I;
                        inb inbVar = j27Var.r;
                        if (inbVar != null) {
                            a27Var2.d(inbVar, true);
                        }
                        a27Var2.s.e(false);
                        a27Var2.r = null;
                        break;
                    case 1:
                        j27Var.d();
                        break;
                    default:
                        a27 a27Var3 = j27Var.I;
                        inb inbVar2 = j27Var.r;
                        if (inbVar2 != null) {
                            a27Var3.d(inbVar2, false);
                        }
                        a27Var3.s.e(false);
                        a27Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, aveVar, activity, false, true);
        c8Var3.c(eve.k7, eve.j7);
        c8Var3.i(1.0f, i4);
        c8Var3.k(md6.M0(2131751291, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: f27
            public final /* synthetic */ j27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                j27 j27Var = this.b;
                switch (b32) {
                    case 0:
                        a27 a27Var2 = j27Var.I;
                        inb inbVar = j27Var.r;
                        if (inbVar != null) {
                            a27Var2.d(inbVar, true);
                        }
                        a27Var2.s.e(false);
                        a27Var2.r = null;
                        break;
                    case 1:
                        j27Var.d();
                        break;
                    default:
                        a27 a27Var3 = j27Var.I;
                        inb inbVar2 = j27Var.r;
                        if (inbVar2 != null) {
                            a27Var3.d(inbVar2, false);
                        }
                        a27Var3.s.e(false);
                        a27Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + pm.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + pm.M(4.0f);
        }
        return this.f.getMeasuredHeight() + pm.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        a27 a27Var = this.I;
        e eVar = a27Var.g;
        if (this.r != null) {
            a27Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new ku1(bundle));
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
        wu8 wu8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / wu8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (wu8Var.getLeft() + ((int) ((wu8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (wu8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new e27(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new h27(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(q33.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : jq7.d4;
        Resources resources = getContext().getResources();
        i27 i27Var = this.H;
        int measuredWidth = (int) (i27Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (i27Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(im2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / jq7.J2));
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
        pm.i3(new ht6(this, (byte) 3), 80L);
    }
}
