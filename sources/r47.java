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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r47 extends Dialog {
    public final q47 H;
    public final /* synthetic */ i47 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final ey8 h;
    public final o47 n;
    public csb r;
    public ValueAnimator s;
    public wf0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r47(i47 i47Var, Activity activity, rb9 rb9Var, wue wueVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.I = i47Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        q47 q47Var = new q47(this, getContext());
        this.H = q47Var;
        final byte b = 1;
        setCancelable(true);
        q47Var.setVisibility(4);
        int i = ave.A8;
        e eVar = i47Var.g;
        ave.u0(i, eVar.getResourceProvider());
        bwe.x(q47Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(q47Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, wueVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        bwe.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        q47Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        o47 o47Var = new o47(getContext());
        this.n = o47Var;
        ey8 ey8Var = new ey8(activity, eVar.getActionBar(), rb9Var, o47Var);
        this.h = ey8Var;
        ey8Var.setCreateThumbFromParent(true);
        q47Var.addView(ey8Var);
        o47Var.setProfileGalleryView(ey8Var);
        q47Var.addView(o47Var);
        textView.setMaxLines(1);
        bwe.X(textView, ave.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(pm.o());
        q47Var.addView(textView);
        bwe.X(textView2, ave.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        q47Var.addView(textView2);
        c8 c8Var = new c8(0, wueVar, activity, true, false);
        int i2 = ave.y8;
        int i3 = ave.z8;
        c8Var.c(i2, i3);
        int i4 = ave.C5;
        c8Var.i(1.0f, i4);
        c8Var.k(rf6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: n47
            public final /* synthetic */ r47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                r47 r47Var = this.b;
                switch (b3) {
                    case 0:
                        i47 i47Var2 = r47Var.I;
                        csb csbVar = r47Var.r;
                        if (csbVar != null) {
                            i47Var2.d(csbVar, true);
                        }
                        i47Var2.s.e(false);
                        i47Var2.r = null;
                        break;
                    case 1:
                        r47Var.d();
                        break;
                    default:
                        i47 i47Var3 = r47Var.I;
                        csb csbVar2 = r47Var.r;
                        if (csbVar2 != null) {
                            i47Var3.d(csbVar2, false);
                        }
                        i47Var3.s.e(false);
                        i47Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, wueVar, activity, false, false);
        c8Var2.c(i2, i3);
        c8Var2.i(1.0f, i4);
        c8Var2.k(rf6.M0(2131745124, null), R.drawable.msg_msgbubble3, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: n47
            public final /* synthetic */ r47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                r47 r47Var = this.b;
                switch (b3) {
                    case 0:
                        i47 i47Var2 = r47Var.I;
                        csb csbVar = r47Var.r;
                        if (csbVar != null) {
                            i47Var2.d(csbVar, true);
                        }
                        i47Var2.s.e(false);
                        i47Var2.r = null;
                        break;
                    case 1:
                        r47Var.d();
                        break;
                    default:
                        i47 i47Var3 = r47Var.I;
                        csb csbVar2 = r47Var.r;
                        if (csbVar2 != null) {
                            i47Var3.d(csbVar2, false);
                        }
                        i47Var3.s.e(false);
                        i47Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, wueVar, activity, false, true);
        c8Var3.c(ave.k7, ave.j7);
        c8Var3.i(1.0f, i4);
        c8Var3.k(rf6.M0(2131751291, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: n47
            public final /* synthetic */ r47 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                r47 r47Var = this.b;
                switch (b32) {
                    case 0:
                        i47 i47Var2 = r47Var.I;
                        csb csbVar = r47Var.r;
                        if (csbVar != null) {
                            i47Var2.d(csbVar, true);
                        }
                        i47Var2.s.e(false);
                        i47Var2.r = null;
                        break;
                    case 1:
                        r47Var.d();
                        break;
                    default:
                        i47 i47Var3 = r47Var.I;
                        csb csbVar2 = r47Var.r;
                        if (csbVar2 != null) {
                            i47Var3.d(csbVar2, false);
                        }
                        i47Var3.s.e(false);
                        i47Var3.r = null;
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
        i47 i47Var = this.I;
        e eVar = i47Var.g;
        if (this.r != null) {
            i47Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new wu1(bundle));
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
        ey8 ey8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / ey8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (ey8Var.getLeft() + ((int) ((ey8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (ey8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new m47(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new p47(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(t43.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : ws7.d4;
        Resources resources = getContext().getResources();
        q47 q47Var = this.H;
        int measuredWidth = (int) (q47Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (q47Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(en2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ws7.J2));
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
        pm.i3(new pt6(this, (byte) 4), 80L);
    }
}
