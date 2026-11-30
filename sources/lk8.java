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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lk8 extends Dialog {
    public float E;
    public float F;
    public final k05 G;
    public final ll0 H;
    public y57 I;
    public boolean J;
    public jk8 K;
    public kk8 L;
    public ec2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public q69 R;
    public ViewGroup S;
    public float T;
    public ViewGroup U;
    public float V;
    public boolean W;
    public float X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final kqb b;
    public float b0;
    public final ik8 c;
    public boolean c0;
    public final ik8 d;
    public boolean d0;
    public final ik8 e;
    public boolean e0;
    public final kr1 f;
    public vt1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final x67 n;
    public lr5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public lk8(Activity activity, kqb kqbVar) {
        super(activity, R.style.TransparentDialog);
        this.r = lr5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = kqbVar;
        ik8 ik8Var = new ik8(this, activity, (byte) 0);
        this.c = ik8Var;
        ik8Var.setOnClickListener(new ls7(this, (byte) 21));
        k05 k05Var = new k05();
        this.G = k05Var;
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.H = ll0Var;
        ll0Var.h = new plc(ik8Var);
        ll0Var.i = ik8Var;
        ik8 ik8Var2 = new ik8(this, activity, (byte) 1);
        this.d = ik8Var2;
        ik8Var2.setClipToPadding(false);
        ik8Var.addView(ik8Var2, que.e(-1, -1, ep7.D1));
        kr1 kr1Var = new kr1((byte) 6, activity, this);
        this.f = kr1Var;
        kr1Var.setAdapter(new bn0((byte) 4, activity, this));
        ik8Var2.addView(kr1Var, que.e(-1, -1, ep7.D1));
        ik8 ik8Var3 = new ik8(this, activity, (byte) 2);
        this.e = ik8Var3;
        ik8Var2.addView(ik8Var3, que.e(-1, -1, ep7.D1));
        x67 x67Var = new x67(activity, kqbVar);
        this.n = x67Var;
        x67Var.a(0, sc6.M0(2131746887, null));
        x67Var.a(1, sc6.M0(2131746886, null));
        ik8Var2.addView(x67Var, que.e(-1, 66, 80));
        x67Var.setOnTabClick(new sj7(kr1Var, (byte) 16));
        jl0 c = ll0Var.c(x67Var, null, false);
        c.q(awd.k(kqbVar));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        x67Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(x67Var.getColor());
        textView.setText(sc6.M0(2131746888, null));
        textView.setGravity(17);
        ik8Var2.addView(textView, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        hk4 hk4Var = new hk4((Object) this, (byte) 28);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(ik8Var, hk4Var);
    }

    public final void a(boolean z, dk8 dk8Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.h0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        final byte b = 0;
        final byte b2 = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ek8
            public final /* synthetic */ lk8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                lk8 lk8Var = this.b;
                switch (b3) {
                    case 0:
                        lk8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        lk8Var.c.invalidate();
                        lk8Var.d.invalidate();
                        jk8 jk8Var = lk8Var.K;
                        if (jk8Var != null) {
                            jk8Var.invalidate();
                        }
                        lk8Var.e();
                        break;
                    default:
                        lk8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.g0.addListener(new qw((Object) this, z, (Object) dk8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.g0;
        t43 t43Var = t43.h;
        valueAnimator3.setInterpolator(t43Var);
        this.g0.setDuration(j);
        this.g0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ek8
            public final /* synthetic */ lk8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                lk8 lk8Var = this.b;
                switch (b3) {
                    case 0:
                        lk8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        lk8Var.c.invalidate();
                        lk8Var.d.invalidate();
                        jk8 jk8Var = lk8Var.K;
                        if (jk8Var != null) {
                            jk8Var.invalidate();
                        }
                        lk8Var.e();
                        break;
                    default:
                        lk8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new dg4((byte) 23, this, z));
        this.h0.setDuration((long) (j * 1.5f));
        this.h0.setInterpolator(t43Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        ec2 ec2Var;
        q69 q69Var;
        if (z && (q69Var = this.R) != null && q69Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
            return;
        }
        if (this.d0) {
            return;
        }
        this.d0 = true;
        this.Z = false;
        kr1 kr1Var = this.f;
        kr1Var.j();
        boolean z2 = kr1Var.getCurrentPosition() == 1;
        if (!z) {
            ec2 ec2Var2 = this.M;
            if (ec2Var2 != null) {
                ec2Var2.setVisibility(0);
                ec2 ec2Var3 = this.M;
                ec2Var3.d6 = null;
                ec2Var3.invalidate();
            }
        } else if (z2 && (ec2Var = this.M) != null) {
            ec2Var.setVisibility(4);
            this.M.invalidate();
        }
        this.e0 = !z;
        d();
        a(false, new dk8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.Z) {
            return;
        }
        ik8 ik8Var = this.c;
        if (ik8Var.getWidth() > 0) {
            ec2 ec2Var = this.M;
            if (ec2Var != null) {
                int[] iArr = new int[2];
                ec2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                lr5 lr5Var = this.r;
                this.X = i - lr5Var.a;
                float f = iArr[1] - lr5Var.b;
                this.Y = f;
                if (!this.c0) {
                    this.c0 = true;
                    this.a0 = f;
                    if (this.U != null) {
                        float height = f + this.M.getHeight() + this.U.getHeight();
                        int height2 = ik8Var.getHeight();
                        lr5 lr5Var2 = this.r;
                        if (height > ((height2 - lr5Var2.b) - lr5Var2.d) - gl.M(66.0f)) {
                            int height3 = ik8Var.getHeight();
                            lr5 lr5Var3 = this.r;
                            this.a0 = ((((height3 - lr5Var3.b) - lr5Var3.d) - gl.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                        }
                    }
                    int Y1 = this.K.Y1(this.Q);
                    this.K.X1(Y1);
                    float W1 = this.K.W1(Y1);
                    float f2 = this.Y;
                    this.b0 = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = ik8Var.getHeight();
                    lr5 lr5Var4 = this.r;
                    int M = ((height4 - lr5Var4.b) - lr5Var4.d) - gl.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = ik8Var.getHeight();
                        lr5 lr5Var5 = this.r;
                        this.b0 = ((((height5 - lr5Var5.b) - lr5Var5.d) - gl.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.S != null) {
                        float height6 = this.b0 + f3 + r3.getHeight();
                        int height7 = ik8Var.getHeight();
                        lr5 lr5Var6 = this.r;
                        if (height6 > (((height7 - lr5Var6.b) - lr5Var6.d) - gl.M(78.0f)) - textView.getHeight()) {
                            int height8 = ik8Var.getHeight();
                            lr5 lr5Var7 = this.r;
                            this.b0 = (((((height8 - lr5Var7.b) - lr5Var7.d) - gl.M(78.0f)) - textView.getHeight()) - r1) - this.S.getHeight();
                        }
                    }
                }
                e();
            } else {
                this.Y = 0.0f;
                this.X = 0.0f;
            }
            this.Z = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        kr1 kr1Var = this.f;
        float positionAnimated = kr1Var.getPositionAnimated();
        float V1 = gl.V1(positionAnimated, 0, -kr1Var.getWidth());
        float V12 = gl.V1(positionAnimated, kr1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Y;
                this.a0 = f;
                float height = f + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                ik8 ik8Var = this.c;
                int height2 = ik8Var.getHeight();
                lr5 lr5Var = this.r;
                if (height > ((height2 - lr5Var.b) - lr5Var.d) - gl.M(66.0f)) {
                    int height3 = ik8Var.getHeight();
                    lr5 lr5Var2 = this.r;
                    this.a0 = ((((height3 - lr5Var2.b) - lr5Var2.d) - gl.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.L.setTranslationX(gl.S1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + V12);
        this.L.setTranslationY(gl.S1(this.Y, this.a0, this.e0 ? 1.0f : this.E));
        ViewGroup viewGroup2 = this.U;
        ik8 ik8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            kk8 kk8Var = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((V12 + 0.0f) + kk8Var.getLeft())) - gl.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup2.setTranslationX((((V12 + 0.0f) + (kk8Var.b3() ? gl.M(48.0f) : 0)) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = ik8Var2.getMeasuredWidth() - (this.U.getX() - V12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - ik8Var2.getTop());
            this.U.setAlpha(this.E);
            float S1 = gl.S1(0.75f, 1.0f, this.E);
            this.U.setScaleX(S1);
            this.U.setScaleY(S1);
        }
        this.K.setTranslationX(gl.S1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + V1);
        this.K.setTranslationY(gl.S1(this.Y, this.b0, this.e0 ? 1.0f : this.E));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W1 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            jk8 jk8Var = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((V1 + 0.0f) + jk8Var.getLeft())) - gl.M(8.0f)) - this.S.getLeft());
            } else {
                viewGroup3.setTranslationX((((V1 + 0.0f) + (jk8Var.b3() ? gl.M(48.0f) : 0)) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = ik8Var2.getMeasuredWidth() - (this.S.getX() - V12);
            this.S.setTranslationY(((this.K.getY() + ((int) W1)) - this.S.getTop()) - ik8Var2.getTop());
            this.S.setAlpha(this.E);
            float S12 = gl.S1(0.75f, 1.0f, this.E);
            this.S.setScaleX(S12);
            this.S.setScaleY(S12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = V12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + gl.M(22.0f)) - ik8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(V1);
        textView.setAlpha(this.E);
        x67 x67Var = this.n;
        x67Var.setSelectedTab(positionAnimated);
        x67Var.setAlpha(this.E);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ik8 ik8Var = this.c;
        setContentView(ik8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ep7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        gl.m(attributes);
        window.setAttributes(attributes);
        ik8Var.setSystemUiVisibility(1284);
        gl.k3(ik8Var, !pqb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            super.show();
            ww9.d(new vu4((Object) this, (byte) 27));
            this.P = true;
            a(true, null);
        }
    }
}
