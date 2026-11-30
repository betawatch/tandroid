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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ul8 extends Dialog {
    public float E;
    public float F;
    public final f15 G;
    public final ll0 H;
    public a77 I;
    public boolean J;
    public sl8 K;
    public tl8 L;
    public fc2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public w79 R;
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
    public final trb b;
    public float b0;
    public final rl8 c;
    public boolean c0;
    public final rl8 d;
    public boolean d0;
    public final rl8 e;
    public boolean e0;
    public final kr1 f;
    public vt1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final z77 n;
    public os5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public ul8(Activity activity, trb trbVar) {
        super(activity, R.style.TransparentDialog);
        this.r = os5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = trbVar;
        rl8 rl8Var = new rl8(this, activity, (byte) 0);
        this.c = rl8Var;
        rl8Var.setOnClickListener(new tt7(this, (byte) 21));
        f15 f15Var = new f15();
        this.G = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.H = ll0Var;
        ll0Var.h = new xmc(rl8Var);
        ll0Var.i = rl8Var;
        rl8 rl8Var2 = new rl8(this, activity, (byte) 1);
        this.d = rl8Var2;
        rl8Var2.setClipToPadding(false);
        rl8Var.addView(rl8Var2, rwe.e(-1, -1, lq7.D1));
        kr1 kr1Var = new kr1((byte) 6, activity, this);
        this.f = kr1Var;
        kr1Var.setAdapter(new bn0((byte) 4, activity, this));
        rl8Var2.addView(kr1Var, rwe.e(-1, -1, lq7.D1));
        rl8 rl8Var3 = new rl8(this, activity, (byte) 2);
        this.e = rl8Var3;
        rl8Var2.addView(rl8Var3, rwe.e(-1, -1, lq7.D1));
        z77 z77Var = new z77(activity, trbVar);
        this.n = z77Var;
        z77Var.a(0, xd6.M0(2131746887, null));
        z77Var.a(1, xd6.M0(2131746886, null));
        rl8Var2.addView(z77Var, rwe.e(-1, 66, 80));
        z77Var.setOnTabClick(new uk7(kr1Var, (byte) 16));
        jl0 c = ll0Var.c(z77Var, null, false);
        c.q(cyd.k(trbVar));
        c.S.e = true;
        c.r(hl.M(8.0f));
        c.s(hl.M(16.0f));
        z77Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(z77Var.getColor());
        textView.setText(xd6.M0(2131746888, null));
        textView.setGravity(17);
        rl8Var2.addView(textView, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        bj4 bj4Var = new bj4((Object) this, (byte) 28);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(rl8Var, bj4Var);
    }

    public final void a(boolean z, ml8 ml8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nl8
            public final /* synthetic */ ul8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                ul8 ul8Var = this.b;
                switch (b3) {
                    case 0:
                        ul8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ul8Var.c.invalidate();
                        ul8Var.d.invalidate();
                        sl8 sl8Var = ul8Var.K;
                        if (sl8Var != null) {
                            sl8Var.invalidate();
                        }
                        ul8Var.e();
                        break;
                    default:
                        ul8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.g0.addListener(new qw((Object) this, z, (Object) ml8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.g0;
        v43 v43Var = v43.h;
        valueAnimator3.setInterpolator(v43Var);
        this.g0.setDuration(j);
        this.g0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nl8
            public final /* synthetic */ ul8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                ul8 ul8Var = this.b;
                switch (b3) {
                    case 0:
                        ul8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ul8Var.c.invalidate();
                        ul8Var.d.invalidate();
                        sl8 sl8Var = ul8Var.K;
                        if (sl8Var != null) {
                            sl8Var.invalidate();
                        }
                        ul8Var.e();
                        break;
                    default:
                        ul8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new jg4((byte) 23, this, z));
        this.h0.setDuration((long) (j * 1.5f));
        this.h0.setInterpolator(v43Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        fc2 fc2Var;
        w79 w79Var;
        if (z && (w79Var = this.R) != null && w79Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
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
            fc2 fc2Var2 = this.M;
            if (fc2Var2 != null) {
                fc2Var2.setVisibility(0);
                fc2 fc2Var3 = this.M;
                fc2Var3.d6 = null;
                fc2Var3.invalidate();
            }
        } else if (z2 && (fc2Var = this.M) != null) {
            fc2Var.setVisibility(4);
            this.M.invalidate();
        }
        this.e0 = !z;
        d();
        a(false, new ml8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.Z) {
            return;
        }
        rl8 rl8Var = this.c;
        if (rl8Var.getWidth() > 0) {
            fc2 fc2Var = this.M;
            if (fc2Var != null) {
                int[] iArr = new int[2];
                fc2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                os5 os5Var = this.r;
                this.X = i - os5Var.a;
                float f = iArr[1] - os5Var.b;
                this.Y = f;
                if (!this.c0) {
                    this.c0 = true;
                    this.a0 = f;
                    if (this.U != null) {
                        float height = f + this.M.getHeight() + this.U.getHeight();
                        int height2 = rl8Var.getHeight();
                        os5 os5Var2 = this.r;
                        if (height > ((height2 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) {
                            int height3 = rl8Var.getHeight();
                            os5 os5Var3 = this.r;
                            this.a0 = ((((height3 - os5Var3.b) - os5Var3.d) - hl.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                        }
                    }
                    int Y1 = this.K.Y1(this.Q);
                    this.K.X1(Y1);
                    float W1 = this.K.W1(Y1);
                    float f2 = this.Y;
                    this.b0 = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = rl8Var.getHeight();
                    os5 os5Var4 = this.r;
                    int M = ((height4 - os5Var4.b) - os5Var4.d) - hl.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = rl8Var.getHeight();
                        os5 os5Var5 = this.r;
                        this.b0 = ((((height5 - os5Var5.b) - os5Var5.d) - hl.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.S != null) {
                        float height6 = this.b0 + f3 + r3.getHeight();
                        int height7 = rl8Var.getHeight();
                        os5 os5Var6 = this.r;
                        if (height6 > (((height7 - os5Var6.b) - os5Var6.d) - hl.M(78.0f)) - textView.getHeight()) {
                            int height8 = rl8Var.getHeight();
                            os5 os5Var7 = this.r;
                            this.b0 = (((((height8 - os5Var7.b) - os5Var7.d) - hl.M(78.0f)) - textView.getHeight()) - r1) - this.S.getHeight();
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
        float V1 = hl.V1(positionAnimated, 0, -kr1Var.getWidth());
        float V12 = hl.V1(positionAnimated, kr1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Y;
                this.a0 = f;
                float height = f + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                rl8 rl8Var = this.c;
                int height2 = rl8Var.getHeight();
                os5 os5Var = this.r;
                if (height > ((height2 - os5Var.b) - os5Var.d) - hl.M(66.0f)) {
                    int height3 = rl8Var.getHeight();
                    os5 os5Var2 = this.r;
                    this.a0 = ((((height3 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.L.setTranslationX(hl.S1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + V12);
        this.L.setTranslationY(hl.S1(this.Y, this.a0, this.e0 ? 1.0f : this.E));
        ViewGroup viewGroup2 = this.U;
        rl8 rl8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            tl8 tl8Var = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((V12 + 0.0f) + tl8Var.getLeft())) - hl.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup2.setTranslationX((((V12 + 0.0f) + (tl8Var.b3() ? hl.M(48.0f) : 0)) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = rl8Var2.getMeasuredWidth() - (this.U.getX() - V12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - rl8Var2.getTop());
            this.U.setAlpha(this.E);
            float S1 = hl.S1(0.75f, 1.0f, this.E);
            this.U.setScaleX(S1);
            this.U.setScaleY(S1);
        }
        this.K.setTranslationX(hl.S1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + V1);
        this.K.setTranslationY(hl.S1(this.Y, this.b0, this.e0 ? 1.0f : this.E));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W1 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            sl8 sl8Var = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((V1 + 0.0f) + sl8Var.getLeft())) - hl.M(8.0f)) - this.S.getLeft());
            } else {
                viewGroup3.setTranslationX((((V1 + 0.0f) + (sl8Var.b3() ? hl.M(48.0f) : 0)) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = rl8Var2.getMeasuredWidth() - (this.S.getX() - V12);
            this.S.setTranslationY(((this.K.getY() + ((int) W1)) - this.S.getTop()) - rl8Var2.getTop());
            this.S.setAlpha(this.E);
            float S12 = hl.S1(0.75f, 1.0f, this.E);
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
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + hl.M(22.0f)) - rl8Var2.getTop()));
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
        z77 z77Var = this.n;
        z77Var.setSelectedTab(positionAnimated);
        z77Var.setAlpha(this.E);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        rl8 rl8Var = this.c;
        setContentView(rl8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = lq7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        hl.m(attributes);
        window.setAttributes(attributes);
        rl8Var.setSystemUiVisibility(1284);
        hl.k3(rl8Var, !xrb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (hl.L1(getContext())) {
            super.show();
            dy9.d(new iv4((Object) this, (byte) 28));
            this.P = true;
            a(true, null);
        }
    }
}
