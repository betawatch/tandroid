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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dr8 extends Dialog {
    public float E;
    public float F;
    public final h55 G;
    public final tm0 H;
    public ab7 I;
    public boolean J;
    public br8 K;
    public cr8 L;
    public yd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public jd9 R;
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
    public final yxb b;
    public float b0;
    public final ar8 c;
    public boolean c0;
    public final ar8 d;
    public boolean d0;
    public final ar8 e;
    public boolean e0;
    public final rs1 f;
    public zu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final ac7 n;
    public uw5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public dr8(Activity activity, yxb yxbVar) {
        super(activity, R.style.TransparentDialog);
        this.r = uw5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = yxbVar;
        ar8 ar8Var = new ar8(this, activity, (byte) 0);
        this.c = ar8Var;
        ar8Var.setOnClickListener(new dc7(this, (byte) 25));
        h55 h55Var = new h55();
        this.G = h55Var;
        tm0 tm0Var = new tm0(h55Var, h55Var, h55Var);
        this.H = tm0Var;
        tm0Var.h = new gtc(ar8Var);
        tm0Var.i = ar8Var;
        ar8 ar8Var2 = new ar8(this, activity, (byte) 1);
        this.d = ar8Var2;
        ar8Var2.setClipToPadding(false);
        ar8Var.addView(ar8Var2, h3f.e(-1, -1, rv7.D1));
        rs1 rs1Var = new rs1((byte) 6, activity, this);
        this.f = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 4, activity, this));
        ar8Var2.addView(rs1Var, h3f.e(-1, -1, rv7.D1));
        ar8 ar8Var3 = new ar8(this, activity, (byte) 2);
        this.e = ar8Var3;
        ar8Var2.addView(ar8Var3, h3f.e(-1, -1, rv7.D1));
        ac7 ac7Var = new ac7(activity, yxbVar);
        this.n = ac7Var;
        ac7Var.a(0, hi6.M0(2131746810, null));
        ac7Var.a(1, hi6.M0(2131746809, null));
        ar8Var2.addView(ac7Var, h3f.e(-1, 66, 80));
        ac7Var.setOnTabClick(new lb7(rs1Var, (byte) 17));
        rm0 c = tm0Var.c(ac7Var, null, false);
        c.q(q4e.k(yxbVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        ac7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ac7Var.getColor());
        textView.setText(hi6.M0(2131746811, null));
        textView.setGravity(17);
        ar8Var2.addView(textView, h3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        pd3 pd3Var = new pd3(this, (byte) 29);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(ar8Var, pd3Var);
    }

    public final void a(boolean z, vq8 vq8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wq8
            public final /* synthetic */ dr8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                dr8 dr8Var = this.b;
                switch (b3) {
                    case 0:
                        dr8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        dr8Var.c.invalidate();
                        dr8Var.d.invalidate();
                        br8 br8Var = dr8Var.K;
                        if (br8Var != null) {
                            br8Var.invalidate();
                        }
                        dr8Var.e();
                        break;
                    default:
                        dr8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.g0.addListener(new nx((Object) this, z, (Object) vq8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.g0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.g0.setDuration(j);
        this.g0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wq8
            public final /* synthetic */ dr8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                dr8 dr8Var = this.b;
                switch (b3) {
                    case 0:
                        dr8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        dr8Var.c.invalidate();
                        dr8Var.d.invalidate();
                        br8 br8Var = dr8Var.K;
                        if (br8Var != null) {
                            br8Var.invalidate();
                        }
                        dr8Var.e();
                        break;
                    default:
                        dr8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new fj4((byte) 23, this, z));
        this.h0.setDuration((long) (j * 1.5f));
        this.h0.setInterpolator(f73Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        yd2 yd2Var;
        jd9 jd9Var;
        if (z && (jd9Var = this.R) != null && jd9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
            return;
        }
        if (this.d0) {
            return;
        }
        this.d0 = true;
        this.Z = false;
        rs1 rs1Var = this.f;
        rs1Var.j();
        boolean z2 = rs1Var.getCurrentPosition() == 1;
        if (!z) {
            yd2 yd2Var2 = this.M;
            if (yd2Var2 != null) {
                yd2Var2.setVisibility(0);
                yd2 yd2Var3 = this.M;
                yd2Var3.g6 = null;
                yd2Var3.invalidate();
            }
        } else if (z2 && (yd2Var = this.M) != null) {
            yd2Var.setVisibility(4);
            this.M.invalidate();
        }
        this.e0 = !z;
        d();
        a(false, new vq8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.Z) {
            return;
        }
        ar8 ar8Var = this.c;
        if (ar8Var.getWidth() > 0) {
            yd2 yd2Var = this.M;
            if (yd2Var != null) {
                int[] iArr = new int[2];
                yd2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                uw5 uw5Var = this.r;
                this.X = i - uw5Var.a;
                float f = iArr[1] - uw5Var.b;
                this.Y = f;
                if (!this.c0) {
                    this.c0 = true;
                    this.a0 = f;
                    if (this.U != null) {
                        float height = f + this.M.getHeight() + this.U.getHeight();
                        int height2 = ar8Var.getHeight();
                        uw5 uw5Var2 = this.r;
                        if (height > ((height2 - uw5Var2.b) - uw5Var2.d) - bm.M(66.0f)) {
                            int height3 = ar8Var.getHeight();
                            uw5 uw5Var3 = this.r;
                            this.a0 = ((((height3 - uw5Var3.b) - uw5Var3.d) - bm.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                        }
                    }
                    int X1 = this.K.X1(this.Q);
                    this.K.W1(X1);
                    float V1 = this.K.V1(X1);
                    float f2 = this.Y;
                    this.b0 = f2;
                    float f3 = (int) V1;
                    float f4 = f2 + f3;
                    int height4 = ar8Var.getHeight();
                    uw5 uw5Var4 = this.r;
                    int M = ((height4 - uw5Var4.b) - uw5Var4.d) - bm.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = ar8Var.getHeight();
                        uw5 uw5Var5 = this.r;
                        this.b0 = ((((height5 - uw5Var5.b) - uw5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.S != null) {
                        float height6 = this.b0 + f3 + r3.getHeight();
                        int height7 = ar8Var.getHeight();
                        uw5 uw5Var6 = this.r;
                        if (height6 > (((height7 - uw5Var6.b) - uw5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                            int height8 = ar8Var.getHeight();
                            uw5 uw5Var7 = this.r;
                            this.b0 = (((((height8 - uw5Var7.b) - uw5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - r1) - this.S.getHeight();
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
        rs1 rs1Var = this.f;
        float positionAnimated = rs1Var.getPositionAnimated();
        float X1 = bm.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = bm.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Y;
                this.a0 = f;
                float height = f + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                ar8 ar8Var = this.c;
                int height2 = ar8Var.getHeight();
                uw5 uw5Var = this.r;
                if (height > ((height2 - uw5Var.b) - uw5Var.d) - bm.M(66.0f)) {
                    int height3 = ar8Var.getHeight();
                    uw5 uw5Var2 = this.r;
                    this.a0 = ((((height3 - uw5Var2.b) - uw5Var2.d) - bm.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.L.setTranslationX(bm.U1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + X12);
        this.L.setTranslationY(bm.U1(this.Y, this.a0, this.e0 ? 1.0f : this.E));
        ViewGroup viewGroup2 = this.U;
        ar8 ar8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            cr8 cr8Var = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((X12 + 0.0f) + cr8Var.getLeft())) - bm.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup2.setTranslationX((((X12 + 0.0f) + (cr8Var.d3() ? bm.M(48.0f) : 0)) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = ar8Var2.getMeasuredWidth() - (this.U.getX() - X12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - ar8Var2.getTop());
            this.U.setAlpha(this.E);
            float U1 = bm.U1(0.75f, 1.0f, this.E);
            this.U.setScaleX(U1);
            this.U.setScaleY(U1);
        }
        this.K.setTranslationX(bm.U1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + X1);
        this.K.setTranslationY(bm.U1(this.Y, this.b0, this.e0 ? 1.0f : this.E));
        if (this.S != null) {
            int X13 = this.K.X1(this.Q);
            this.K.W1(X13);
            float V1 = this.K.V1(X13);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            br8 br8Var = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((X1 + 0.0f) + br8Var.getLeft())) - bm.M(8.0f)) - this.S.getLeft());
            } else {
                viewGroup3.setTranslationX((((X1 + 0.0f) + (br8Var.d3() ? bm.M(48.0f) : 0)) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = ar8Var2.getMeasuredWidth() - (this.S.getX() - X12);
            this.S.setTranslationY(((this.K.getY() + ((int) V1)) - this.S.getTop()) - ar8Var2.getTop());
            this.S.setAlpha(this.E);
            float U12 = bm.U1(0.75f, 1.0f, this.E);
            this.S.setScaleX(U12);
            this.S.setScaleY(U12);
        }
        if (this.e0) {
            this.L.setAlpha(this.E);
            this.K.setAlpha(this.E);
        }
        if (this.R != null) {
            float max = X12 + Math.max(0.0f, ((this.L.getBoundsLeft() + this.L.getBoundsRight()) / 2.0f) - (this.R.getWidth() * 0.8f));
            this.R.setTranslationX(max);
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + bm.M(22.0f)) - ar8Var2.getTop()));
            this.R.setAlpha(this.E);
            View windowView = this.R.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.E);
            }
        }
        TextView textView = this.h;
        textView.setTranslationX(X1);
        textView.setAlpha(this.E);
        ac7 ac7Var = this.n;
        ac7Var.setSelectedTab(positionAnimated);
        ac7Var.setAlpha(this.E);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ar8 ar8Var = this.c;
        setContentView(ar8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = rv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        ar8Var.setSystemUiVisibility(1284);
        bm.m3(ar8Var, !cyb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            j3a.d(new gy4((Object) this, (byte) 29));
            this.P = true;
            a(true, null);
        }
    }
}
