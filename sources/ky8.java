// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ky8 extends Dialog {
    public float H;
    public float I;
    public final eb5 J;
    public final jo0 K;
    public qh7 L;
    public boolean M;
    public iy8 N;
    public jy8 O;
    public dg2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public bl9 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final z6c b;
    public float b0;
    public final hy8 c;
    public boolean c0;
    public final hy8 d;
    public float d0;
    public final hy8 e;
    public float e0;
    public final eu1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public ow1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final qi7 n;
    public x26 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public ky8(Activity activity, z6c z6cVar) {
        super(activity, R.style.TransparentDialog);
        this.r = x26.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = z6cVar;
        hy8 hy8Var = new hy8(this, activity, (byte) 0);
        this.c = hy8Var;
        hy8Var.setOnClickListener(new tw6(this, (byte) 28));
        eb5 eb5Var = new eb5();
        this.J = eb5Var;
        jo0 jo0Var = new jo0(eb5Var, eb5Var, eb5Var);
        this.K = jo0Var;
        jo0Var.h = new r4d(hy8Var);
        jo0Var.i = hy8Var;
        hy8 hy8Var2 = new hy8(this, activity, (byte) 1);
        this.d = hy8Var2;
        hy8Var2.setClipToPadding(false);
        hy8Var.addView(hy8Var2, eff.e(-1, -1, v28.D1));
        eu1 eu1Var = new eu1((byte) 6, activity, this);
        this.f = eu1Var;
        eu1Var.setAdapter(new zp0((byte) 4, activity, this));
        hy8Var2.addView(eu1Var, eff.e(-1, -1, v28.D1));
        hy8 hy8Var3 = new hy8(this, activity, (byte) 2);
        this.e = hy8Var3;
        hy8Var2.addView(hy8Var3, eff.e(-1, -1, v28.D1));
        qi7 qi7Var = new qi7(activity, z6cVar);
        this.n = qi7Var;
        qi7Var.a(0, uo6.M0(2131746732, null));
        qi7Var.a(1, uo6.M0(2131746731, null));
        hy8Var2.addView(qi7Var, eff.e(-1, 66, 80));
        qi7Var.setOnTabClick(new bi7(eu1Var, (byte) 17));
        ho0 c = jo0Var.c(qi7Var, null, false);
        c.q(che.k(z6cVar));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        qi7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(qi7Var.getColor());
        textView.setText(uo6.M0(2131746733, null));
        textView.setGravity(17);
        hy8Var2.addView(textView, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        mo4 mo4Var = new mo4((Object) this, (byte) 29);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(hy8Var, mo4Var);
    }

    public final void a(boolean z, cy8 cy8Var) {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.k0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        final byte b = 0;
        final byte b2 = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.j0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: dy8
            public final /* synthetic */ ky8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                ky8 ky8Var = this.b;
                switch (b3) {
                    case 0:
                        ky8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ky8Var.c.invalidate();
                        ky8Var.d.invalidate();
                        iy8 iy8Var = ky8Var.N;
                        if (iy8Var != null) {
                            iy8Var.invalidate();
                        }
                        ky8Var.e();
                        break;
                    default:
                        ky8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.j0.addListener(new qy((Object) this, z, (Object) cy8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.j0;
        k93 k93Var = k93.h;
        valueAnimator3.setInterpolator(k93Var);
        this.j0.setDuration(j);
        this.j0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: dy8
            public final /* synthetic */ ky8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                ky8 ky8Var = this.b;
                switch (b3) {
                    case 0:
                        ky8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ky8Var.c.invalidate();
                        ky8Var.d.invalidate();
                        iy8 iy8Var = ky8Var.N;
                        if (iy8Var != null) {
                            iy8Var.invalidate();
                        }
                        ky8Var.e();
                        break;
                    default:
                        ky8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.k0.addListener(new wp4((byte) 22, this, z));
        this.k0.setDuration((long) (j * 1.5f));
        this.k0.setInterpolator(k93Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        dg2 dg2Var;
        bl9 bl9Var;
        if (z && (bl9Var = this.U) != null && bl9Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
            return;
        }
        if (this.g0) {
            return;
        }
        this.g0 = true;
        this.c0 = false;
        eu1 eu1Var = this.f;
        eu1Var.j();
        boolean z2 = eu1Var.getCurrentPosition() == 1;
        if (!z) {
            dg2 dg2Var2 = this.P;
            if (dg2Var2 != null) {
                dg2Var2.setVisibility(0);
                dg2 dg2Var3 = this.P;
                dg2Var3.j6 = null;
                dg2Var3.invalidate();
            }
        } else if (z2 && (dg2Var = this.P) != null) {
            dg2Var.setVisibility(4);
            this.P.invalidate();
        }
        this.h0 = !z;
        d();
        a(false, new cy8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.c0) {
            return;
        }
        hy8 hy8Var = this.c;
        if (hy8Var.getWidth() > 0) {
            dg2 dg2Var = this.P;
            if (dg2Var != null) {
                int[] iArr = new int[2];
                dg2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                x26 x26Var = this.r;
                this.a0 = i - x26Var.a;
                float f = iArr[1] - x26Var.b;
                this.b0 = f;
                if (!this.f0) {
                    this.f0 = true;
                    this.d0 = f;
                    if (this.X != null) {
                        float height = f + this.P.getHeight() + this.X.getHeight();
                        int height2 = hy8Var.getHeight();
                        x26 x26Var2 = this.r;
                        if (height > ((height2 - x26Var2.b) - x26Var2.d) - cn.M(66.0f)) {
                            int height3 = hy8Var.getHeight();
                            x26 x26Var3 = this.r;
                            this.d0 = ((((height3 - x26Var3.b) - x26Var3.d) - cn.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                        }
                    }
                    int b2 = this.N.b2(this.T);
                    this.N.a2(b2);
                    float Z1 = this.N.Z1(b2);
                    float f2 = this.b0;
                    this.e0 = f2;
                    float f3 = (int) Z1;
                    float f4 = f2 + f3;
                    int height4 = hy8Var.getHeight();
                    x26 x26Var4 = this.r;
                    int M = ((height4 - x26Var4.b) - x26Var4.d) - cn.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = hy8Var.getHeight();
                        x26 x26Var5 = this.r;
                        this.e0 = ((((height5 - x26Var5.b) - x26Var5.d) - cn.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.V != null) {
                        float height6 = this.e0 + f3 + r3.getHeight();
                        int height7 = hy8Var.getHeight();
                        x26 x26Var6 = this.r;
                        if (height6 > (((height7 - x26Var6.b) - x26Var6.d) - cn.M(78.0f)) - textView.getHeight()) {
                            int height8 = hy8Var.getHeight();
                            x26 x26Var7 = this.r;
                            this.e0 = (((((height8 - x26Var7.b) - x26Var7.d) - cn.M(78.0f)) - textView.getHeight()) - r1) - this.V.getHeight();
                        }
                    }
                }
                e();
            } else {
                this.b0 = 0.0f;
                this.a0 = 0.0f;
            }
            this.c0 = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        eu1 eu1Var = this.f;
        float positionAnimated = eu1Var.getPositionAnimated();
        float Y1 = cn.Y1(positionAnimated, 0, -eu1Var.getWidth());
        float Y12 = cn.Y1(positionAnimated, eu1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.b0;
                this.d0 = f;
                float height = f + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                hy8 hy8Var = this.c;
                int height2 = hy8Var.getHeight();
                x26 x26Var = this.r;
                if (height > ((height2 - x26Var.b) - x26Var.d) - cn.M(66.0f)) {
                    int height3 = hy8Var.getHeight();
                    x26 x26Var2 = this.r;
                    this.d0 = ((((height3 - x26Var2.b) - x26Var2.d) - cn.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.O.setTranslationX(cn.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y12);
        this.O.setTranslationY(cn.V1(this.b0, this.d0, this.h0 ? 1.0f : this.H));
        ViewGroup viewGroup2 = this.X;
        hy8 hy8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            jy8 jy8Var = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + jy8Var.getLeft())) - cn.M(8.0f)) - this.X.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (jy8Var.n3() ? cn.M(48.0f) : 0)) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = hy8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - hy8Var2.getTop());
            this.X.setAlpha(this.H);
            float V1 = cn.V1(0.75f, 1.0f, this.H);
            this.X.setScaleX(V1);
            this.X.setScaleY(V1);
        }
        this.N.setTranslationX(cn.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y1);
        this.N.setTranslationY(cn.V1(this.b0, this.e0, this.h0 ? 1.0f : this.H));
        if (this.V != null) {
            int b2 = this.N.b2(this.T);
            this.N.a2(b2);
            float Z1 = this.N.Z1(b2);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            iy8 iy8Var = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + iy8Var.getLeft())) - cn.M(8.0f)) - this.V.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (iy8Var.n3() ? cn.M(48.0f) : 0)) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = hy8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) Z1)) - this.V.getTop()) - hy8Var2.getTop());
            this.V.setAlpha(this.H);
            float V12 = cn.V1(0.75f, 1.0f, this.H);
            this.V.setScaleX(V12);
            this.V.setScaleY(V12);
        }
        if (this.h0) {
            this.O.setAlpha(this.H);
            this.N.setAlpha(this.H);
        }
        if (this.U != null) {
            float max = Y12 + Math.max(0.0f, ((this.O.getBoundsLeft() + this.O.getBoundsRight()) / 2.0f) - (this.U.getWidth() * 0.8f));
            this.U.setTranslationX(max);
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + cn.M(22.0f)) - hy8Var2.getTop()));
            this.U.setAlpha(this.H);
            View windowView = this.U.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.H);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.H);
        qi7 qi7Var = this.n;
        qi7Var.setSelectedTab(positionAnimated);
        qi7Var.setAlpha(this.H);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        hy8 hy8Var = this.c;
        setContentView(hy8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = v28.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        cn.m(attributes);
        window.setAttributes(attributes);
        hy8Var.setSystemUiVisibility(1284);
        cn.n3(hy8Var, !d7c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            super.show();
            qba.d(new m35((Object) this, (byte) 29));
            this.S = true;
            a(true, null);
        }
    }
}
