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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tk8 extends Dialog {
    public float H;
    public float I;
    public final j25 J;
    public final bn0 K;
    public n57 L;
    public boolean M;
    public rk8 N;
    public sk8 O;
    public nb2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public o59 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final ave b;
    public float b0;
    public final qk8 c;
    public boolean c0;
    public final qk8 d;
    public float d0;
    public final qk8 e;
    public float e0;
    public final lr1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public nt1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final i67 n;
    public wr5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public tk8(Activity activity, ave aveVar) {
        super(activity, R.style.TransparentDialog);
        this.r = wr5.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = aveVar;
        qk8 qk8Var = new qk8(this, activity, (byte) 0);
        this.c = qk8Var;
        qk8Var.setOnClickListener(new gl6(this, (byte) 28));
        j25 j25Var = new j25();
        this.J = j25Var;
        bn0 bn0Var = new bn0(j25Var, j25Var, j25Var);
        this.K = bn0Var;
        bn0Var.h = new vrf(qk8Var);
        bn0Var.i = qk8Var;
        qk8 qk8Var2 = new qk8(this, activity, (byte) 1);
        this.d = qk8Var2;
        qk8Var2.setClipToPadding(false);
        qk8Var.addView(qk8Var2, f2i.e(-1, -1, jq7.D1));
        byte b = 7;
        lr1 lr1Var = new lr1(b, activity, this);
        this.f = lr1Var;
        lr1Var.setAdapter(new qo0((byte) 5, activity, this));
        qk8Var2.addView(lr1Var, f2i.e(-1, -1, jq7.D1));
        qk8 qk8Var3 = new qk8(this, activity, (byte) 2);
        this.e = qk8Var3;
        qk8Var2.addView(qk8Var3, f2i.e(-1, -1, jq7.D1));
        i67 i67Var = new i67(activity, aveVar);
        this.n = i67Var;
        i67Var.a(0, md6.M0(2131746699, null));
        i67Var.a(1, md6.M0(2131746698, null));
        qk8Var2.addView(i67Var, f2i.e(-1, 66, 80));
        i67Var.setOnTabClick(new w57(lr1Var, (byte) 17));
        zm0 c = bn0Var.c(i67Var, null, false);
        c.q(n3h.k(aveVar));
        c.V.e = true;
        c.r(pm.M(8.0f));
        c.s(pm.M(16.0f));
        i67Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(i67Var.getColor());
        textView.setText(md6.M0(2131746700, null));
        textView.setGravity(17);
        qk8Var2.addView(textView, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        vm7 vm7Var = new vm7(this, b);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(qk8Var, vm7Var);
    }

    public final void a(boolean z, lk8 lk8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mk8
            public final /* synthetic */ tk8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                tk8 tk8Var = this.b;
                switch (b3) {
                    case 0:
                        tk8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        tk8Var.c.invalidate();
                        tk8Var.d.invalidate();
                        rk8 rk8Var = tk8Var.N;
                        if (rk8Var != null) {
                            rk8Var.invalidate();
                        }
                        tk8Var.e();
                        break;
                    default:
                        tk8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.j0.addListener(new ux((Object) this, z, (Object) lk8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.j0;
        q33 q33Var = q33.h;
        valueAnimator3.setInterpolator(q33Var);
        this.j0.setDuration(j);
        this.j0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mk8
            public final /* synthetic */ tk8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                tk8 tk8Var = this.b;
                switch (b3) {
                    case 0:
                        tk8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        tk8Var.c.invalidate();
                        tk8Var.d.invalidate();
                        rk8 rk8Var = tk8Var.N;
                        if (rk8Var != null) {
                            rk8Var.invalidate();
                        }
                        tk8Var.e();
                        break;
                    default:
                        tk8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.k0.addListener(new ph4(this, z, (byte) 22));
        this.k0.setDuration((long) (j * 1.5f));
        this.k0.setInterpolator(q33Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        nb2 nb2Var;
        o59 o59Var;
        if (z && (o59Var = this.U) != null && o59Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
            return;
        }
        if (this.g0) {
            return;
        }
        this.g0 = true;
        this.c0 = false;
        lr1 lr1Var = this.f;
        lr1Var.j();
        boolean z2 = lr1Var.getCurrentPosition() == 1;
        if (!z) {
            nb2 nb2Var2 = this.P;
            if (nb2Var2 != null) {
                nb2Var2.setVisibility(0);
                nb2 nb2Var3 = this.P;
                nb2Var3.j6 = null;
                nb2Var3.invalidate();
            }
        } else if (z2 && (nb2Var = this.P) != null) {
            nb2Var.setVisibility(4);
            this.P.invalidate();
        }
        this.h0 = !z;
        d();
        a(false, new lk8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.c0) {
            return;
        }
        qk8 qk8Var = this.c;
        if (qk8Var.getWidth() > 0) {
            nb2 nb2Var = this.P;
            if (nb2Var != null) {
                int[] iArr = new int[2];
                nb2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                wr5 wr5Var = this.r;
                this.a0 = i - wr5Var.a;
                float f = iArr[1] - wr5Var.b;
                this.b0 = f;
                if (!this.f0) {
                    this.f0 = true;
                    this.d0 = f;
                    if (this.X != null) {
                        float height = f + this.P.getHeight() + this.X.getHeight();
                        int height2 = qk8Var.getHeight();
                        wr5 wr5Var2 = this.r;
                        if (height > ((height2 - wr5Var2.b) - wr5Var2.d) - pm.M(66.0f)) {
                            int height3 = qk8Var.getHeight();
                            wr5 wr5Var3 = this.r;
                            this.d0 = ((((height3 - wr5Var3.b) - wr5Var3.d) - pm.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                        }
                    }
                    int e2 = this.N.e2(this.T);
                    this.N.d2(e2);
                    float c2 = this.N.c2(e2);
                    float f2 = this.b0;
                    this.e0 = f2;
                    float f3 = (int) c2;
                    float f4 = f2 + f3;
                    int height4 = qk8Var.getHeight();
                    wr5 wr5Var4 = this.r;
                    int M = ((height4 - wr5Var4.b) - wr5Var4.d) - pm.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = qk8Var.getHeight();
                        wr5 wr5Var5 = this.r;
                        this.e0 = ((((height5 - wr5Var5.b) - wr5Var5.d) - pm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.V != null) {
                        float height6 = this.e0 + f3 + r3.getHeight();
                        int height7 = qk8Var.getHeight();
                        wr5 wr5Var6 = this.r;
                        if (height6 > (((height7 - wr5Var6.b) - wr5Var6.d) - pm.M(78.0f)) - textView.getHeight()) {
                            int height8 = qk8Var.getHeight();
                            wr5 wr5Var7 = this.r;
                            this.e0 = (((((height8 - wr5Var7.b) - wr5Var7.d) - pm.M(78.0f)) - textView.getHeight()) - r1) - this.V.getHeight();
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
        lr1 lr1Var = this.f;
        float positionAnimated = lr1Var.getPositionAnimated();
        float Y1 = pm.Y1(positionAnimated, 0, -lr1Var.getWidth());
        float Y12 = pm.Y1(positionAnimated, lr1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.b0;
                this.d0 = f;
                float height = f + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                qk8 qk8Var = this.c;
                int height2 = qk8Var.getHeight();
                wr5 wr5Var = this.r;
                if (height > ((height2 - wr5Var.b) - wr5Var.d) - pm.M(66.0f)) {
                    int height3 = qk8Var.getHeight();
                    wr5 wr5Var2 = this.r;
                    this.d0 = ((((height3 - wr5Var2.b) - wr5Var2.d) - pm.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.O.setTranslationX(pm.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y12);
        this.O.setTranslationY(pm.V1(this.b0, this.d0, this.h0 ? 1.0f : this.H));
        ViewGroup viewGroup2 = this.X;
        qk8 qk8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            sk8 sk8Var = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + sk8Var.getLeft())) - pm.M(8.0f)) - this.X.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (sk8Var.q3() ? pm.M(48.0f) : 0)) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = qk8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - qk8Var2.getTop());
            this.X.setAlpha(this.H);
            float V1 = pm.V1(0.75f, 1.0f, this.H);
            this.X.setScaleX(V1);
            this.X.setScaleY(V1);
        }
        this.N.setTranslationX(pm.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y1);
        this.N.setTranslationY(pm.V1(this.b0, this.e0, this.h0 ? 1.0f : this.H));
        if (this.V != null) {
            int e2 = this.N.e2(this.T);
            this.N.d2(e2);
            float c2 = this.N.c2(e2);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            rk8 rk8Var = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + rk8Var.getLeft())) - pm.M(8.0f)) - this.V.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (rk8Var.q3() ? pm.M(48.0f) : 0)) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = qk8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) c2)) - this.V.getTop()) - qk8Var2.getTop());
            this.V.setAlpha(this.H);
            float V12 = pm.V1(0.75f, 1.0f, this.H);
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
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + pm.M(22.0f)) - qk8Var2.getTop()));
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
        i67 i67Var = this.n;
        i67Var.setSelectedTab(positionAnimated);
        i67Var.setAlpha(this.H);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        qk8 qk8Var = this.c;
        setContentView(qk8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = jq7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        pm.m(attributes);
        window.setAttributes(attributes);
        qk8Var.setSystemUiVisibility(1284);
        pm.o3(qk8Var, !eve.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
            fu9.d(new zu4((Object) this, (byte) 29));
            this.S = true;
            a(true, null);
        }
    }
}
