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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pn8 extends Dialog {
    public float E;
    public float F;
    public final y25 G;
    public final jm0 H;
    public u87 I;
    public boolean J;
    public nn8 K;
    public on8 L;
    public md2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public s99 R;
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
    public final stb b;
    public float b0;
    public final mn8 c;
    public boolean c0;
    public final mn8 d;
    public boolean d0;
    public final mn8 e;
    public boolean e0;
    public final js1 f;
    public vu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final u97 n;
    public gu5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public pn8(Activity activity, stb stbVar) {
        super(activity, R.style.TransparentDialog);
        this.r = gu5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = stbVar;
        mn8 mn8Var = new mn8(this, activity, (byte) 0);
        this.c = mn8Var;
        mn8Var.setOnClickListener(new ov7(this, (byte) 21));
        y25 y25Var = new y25();
        this.G = y25Var;
        jm0 jm0Var = new jm0(y25Var, y25Var, y25Var);
        this.H = jm0Var;
        jm0Var.h = new zoc(mn8Var);
        jm0Var.i = mn8Var;
        mn8 mn8Var2 = new mn8(this, activity, (byte) 1);
        this.d = mn8Var2;
        mn8Var2.setClipToPadding(false);
        mn8Var.addView(mn8Var2, sye.e(-1, -1, es7.D1));
        js1 js1Var = new js1((byte) 6, activity, this);
        this.f = js1Var;
        js1Var.setAdapter(new zn0((byte) 4, activity, this));
        mn8Var2.addView(js1Var, sye.e(-1, -1, es7.D1));
        mn8 mn8Var3 = new mn8(this, activity, (byte) 2);
        this.e = mn8Var3;
        mn8Var2.addView(mn8Var3, sye.e(-1, -1, es7.D1));
        u97 u97Var = new u97(activity, stbVar);
        this.n = u97Var;
        u97Var.a(0, qf6.M0(2131746882, null));
        u97Var.a(1, qf6.M0(2131746881, null));
        mn8Var2.addView(u97Var, sye.e(-1, 66, 80));
        u97Var.setOnTabClick(new lm7(js1Var, (byte) 16));
        hm0 c = jm0Var.c(u97Var, null, false);
        c.q(h0e.k(stbVar));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        u97Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(u97Var.getColor());
        textView.setText(qf6.M0(2131746883, null));
        textView.setGravity(17);
        mn8Var2.addView(textView, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        ap3 ap3Var = new ap3((Object) this, (byte) 24);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(mn8Var, ap3Var);
    }

    public final void a(boolean z, hn8 hn8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in8
            public final /* synthetic */ pn8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                pn8 pn8Var = this.b;
                switch (b3) {
                    case 0:
                        pn8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        pn8Var.c.invalidate();
                        pn8Var.d.invalidate();
                        nn8 nn8Var = pn8Var.K;
                        if (nn8Var != null) {
                            nn8Var.invalidate();
                        }
                        pn8Var.e();
                        break;
                    default:
                        pn8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.g0.addListener(new dx((Object) this, z, (Object) hn8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.g0;
        k63 k63Var = k63.h;
        valueAnimator3.setInterpolator(k63Var);
        this.g0.setDuration(j);
        this.g0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in8
            public final /* synthetic */ pn8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                pn8 pn8Var = this.b;
                switch (b3) {
                    case 0:
                        pn8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        pn8Var.c.invalidate();
                        pn8Var.d.invalidate();
                        nn8 nn8Var = pn8Var.K;
                        if (nn8Var != null) {
                            nn8Var.invalidate();
                        }
                        pn8Var.e();
                        break;
                    default:
                        pn8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new ai4((byte) 23, this, z));
        this.h0.setDuration((long) (j * 1.5f));
        this.h0.setInterpolator(k63Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        md2 md2Var;
        s99 s99Var;
        if (z && (s99Var = this.R) != null && s99Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
            return;
        }
        if (this.d0) {
            return;
        }
        this.d0 = true;
        this.Z = false;
        js1 js1Var = this.f;
        js1Var.h();
        boolean z2 = js1Var.getCurrentPosition() == 1;
        if (!z) {
            md2 md2Var2 = this.M;
            if (md2Var2 != null) {
                md2Var2.setVisibility(0);
                md2 md2Var3 = this.M;
                md2Var3.g6 = null;
                md2Var3.invalidate();
            }
        } else if (z2 && (md2Var = this.M) != null) {
            md2Var.setVisibility(4);
            this.M.invalidate();
        }
        this.e0 = !z;
        d();
        a(false, new hn8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.Z) {
            return;
        }
        mn8 mn8Var = this.c;
        if (mn8Var.getWidth() > 0) {
            md2 md2Var = this.M;
            if (md2Var != null) {
                int[] iArr = new int[2];
                md2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                gu5 gu5Var = this.r;
                this.X = i - gu5Var.a;
                float f = iArr[1] - gu5Var.b;
                this.Y = f;
                if (!this.c0) {
                    this.c0 = true;
                    this.a0 = f;
                    if (this.U != null) {
                        float height = f + this.M.getHeight() + this.U.getHeight();
                        int height2 = mn8Var.getHeight();
                        gu5 gu5Var2 = this.r;
                        if (height > ((height2 - gu5Var2.b) - gu5Var2.d) - pl.M(66.0f)) {
                            int height3 = mn8Var.getHeight();
                            gu5 gu5Var3 = this.r;
                            this.a0 = ((((height3 - gu5Var3.b) - gu5Var3.d) - pl.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                        }
                    }
                    int Y1 = this.K.Y1(this.Q);
                    this.K.X1(Y1);
                    float W1 = this.K.W1(Y1);
                    float f2 = this.Y;
                    this.b0 = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = mn8Var.getHeight();
                    gu5 gu5Var4 = this.r;
                    int M = ((height4 - gu5Var4.b) - gu5Var4.d) - pl.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = mn8Var.getHeight();
                        gu5 gu5Var5 = this.r;
                        this.b0 = ((((height5 - gu5Var5.b) - gu5Var5.d) - pl.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.S != null) {
                        float height6 = this.b0 + f3 + r3.getHeight();
                        int height7 = mn8Var.getHeight();
                        gu5 gu5Var6 = this.r;
                        if (height6 > (((height7 - gu5Var6.b) - gu5Var6.d) - pl.M(78.0f)) - textView.getHeight()) {
                            int height8 = mn8Var.getHeight();
                            gu5 gu5Var7 = this.r;
                            this.b0 = (((((height8 - gu5Var7.b) - gu5Var7.d) - pl.M(78.0f)) - textView.getHeight()) - r1) - this.S.getHeight();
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
        js1 js1Var = this.f;
        float positionAnimated = js1Var.getPositionAnimated();
        float W1 = pl.W1(positionAnimated, 0, -js1Var.getWidth());
        float W12 = pl.W1(positionAnimated, js1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Y;
                this.a0 = f;
                float height = f + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                mn8 mn8Var = this.c;
                int height2 = mn8Var.getHeight();
                gu5 gu5Var = this.r;
                if (height > ((height2 - gu5Var.b) - gu5Var.d) - pl.M(66.0f)) {
                    int height3 = mn8Var.getHeight();
                    gu5 gu5Var2 = this.r;
                    this.a0 = ((((height3 - gu5Var2.b) - gu5Var2.d) - pl.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.L.setTranslationX(pl.T1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + W12);
        this.L.setTranslationY(pl.T1(this.Y, this.a0, this.e0 ? 1.0f : this.E));
        ViewGroup viewGroup2 = this.U;
        mn8 mn8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            on8 on8Var = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((W12 + 0.0f) + on8Var.getLeft())) - pl.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup2.setTranslationX((((W12 + 0.0f) + (on8Var.b3() ? pl.M(48.0f) : 0)) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = mn8Var2.getMeasuredWidth() - (this.U.getX() - W12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - mn8Var2.getTop());
            this.U.setAlpha(this.E);
            float T1 = pl.T1(0.75f, 1.0f, this.E);
            this.U.setScaleX(T1);
            this.U.setScaleY(T1);
        }
        this.K.setTranslationX(pl.T1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + W1);
        this.K.setTranslationY(pl.T1(this.Y, this.b0, this.e0 ? 1.0f : this.E));
        if (this.S != null) {
            int Y1 = this.K.Y1(this.Q);
            this.K.X1(Y1);
            float W13 = this.K.W1(Y1);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            nn8 nn8Var = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((W1 + 0.0f) + nn8Var.getLeft())) - pl.M(8.0f)) - this.S.getLeft());
            } else {
                viewGroup3.setTranslationX((((W1 + 0.0f) + (nn8Var.b3() ? pl.M(48.0f) : 0)) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = mn8Var2.getMeasuredWidth() - (this.S.getX() - W12);
            this.S.setTranslationY(((this.K.getY() + ((int) W13)) - this.S.getTop()) - mn8Var2.getTop());
            this.S.setAlpha(this.E);
            float T12 = pl.T1(0.75f, 1.0f, this.E);
            this.S.setScaleX(T12);
            this.S.setScaleY(T12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = W12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + pl.M(22.0f)) - mn8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(W1);
        textView.setAlpha(this.E);
        u97 u97Var = this.n;
        u97Var.setSelectedTab(positionAnimated);
        u97Var.setAlpha(this.E);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        mn8 mn8Var = this.c;
        setContentView(mn8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = es7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        pl.m(attributes);
        window.setAttributes(attributes);
        mn8Var.setSystemUiVisibility(1284);
        pl.l3(mn8Var, !wtb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            super.show();
            wz9.d(new ax4((Object) this, (byte) 28));
            this.P = true;
            a(true, null);
        }
    }
}
