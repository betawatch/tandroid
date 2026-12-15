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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class er8 extends Dialog {
    public float E;
    public float F;
    public final i55 G;
    public final tm0 H;
    public bb7 I;
    public boolean J;
    public cr8 K;
    public dr8 L;
    public yd2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public kd9 R;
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
    public final ayb b;
    public float b0;
    public final br8 c;
    public boolean c0;
    public final br8 d;
    public boolean d0;
    public final br8 e;
    public boolean e0;
    public final rs1 f;
    public zu1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final bc7 n;
    public vw5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public er8(Activity activity, ayb aybVar) {
        super(activity, R.style.TransparentDialog);
        this.r = vw5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = aybVar;
        br8 br8Var = new br8(this, activity, (byte) 0);
        this.c = br8Var;
        br8Var.setOnClickListener(new ec7(this, (byte) 25));
        i55 i55Var = new i55();
        this.G = i55Var;
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        this.H = tm0Var;
        tm0Var.h = new itc(br8Var);
        tm0Var.i = br8Var;
        br8 br8Var2 = new br8(this, activity, (byte) 1);
        this.d = br8Var2;
        br8Var2.setClipToPadding(false);
        br8Var.addView(br8Var2, j3f.e(-1, -1, sv7.D1));
        rs1 rs1Var = new rs1((byte) 6, activity, this);
        this.f = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 4, activity, this));
        br8Var2.addView(rs1Var, j3f.e(-1, -1, sv7.D1));
        br8 br8Var3 = new br8(this, activity, (byte) 2);
        this.e = br8Var3;
        br8Var2.addView(br8Var3, j3f.e(-1, -1, sv7.D1));
        bc7 bc7Var = new bc7(activity, aybVar);
        this.n = bc7Var;
        bc7Var.a(0, ii6.M0(2131746810, null));
        bc7Var.a(1, ii6.M0(2131746809, null));
        br8Var2.addView(bc7Var, j3f.e(-1, 66, 80));
        bc7Var.setOnTabClick(new mb7(rs1Var, (byte) 17));
        rm0 c = tm0Var.c(bc7Var, null, false);
        c.q(s4e.k(aybVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        bc7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(bc7Var.getColor());
        textView.setText(ii6.M0(2131746811, null));
        textView.setGravity(17);
        br8Var2.addView(textView, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        pd3 pd3Var = new pd3(this, (byte) 29);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(br8Var, pd3Var);
    }

    public final void a(boolean z, wq8 wq8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xq8
            public final /* synthetic */ er8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                er8 er8Var = this.b;
                switch (b3) {
                    case 0:
                        er8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        er8Var.c.invalidate();
                        er8Var.d.invalidate();
                        cr8 cr8Var = er8Var.K;
                        if (cr8Var != null) {
                            cr8Var.invalidate();
                        }
                        er8Var.e();
                        break;
                    default:
                        er8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.g0.addListener(new nx((Object) this, z, (Object) wq8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.g0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.g0.setDuration(j);
        this.g0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xq8
            public final /* synthetic */ er8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                er8 er8Var = this.b;
                switch (b3) {
                    case 0:
                        er8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        er8Var.c.invalidate();
                        er8Var.d.invalidate();
                        cr8 cr8Var = er8Var.K;
                        if (cr8Var != null) {
                            cr8Var.invalidate();
                        }
                        er8Var.e();
                        break;
                    default:
                        er8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new gj4((byte) 23, this, z));
        this.h0.setDuration((long) (j * 1.5f));
        this.h0.setInterpolator(f73Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        yd2 yd2Var;
        kd9 kd9Var;
        if (z && (kd9Var = this.R) != null && kd9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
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
        a(false, new wq8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.Z) {
            return;
        }
        br8 br8Var = this.c;
        if (br8Var.getWidth() > 0) {
            yd2 yd2Var = this.M;
            if (yd2Var != null) {
                int[] iArr = new int[2];
                yd2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                vw5 vw5Var = this.r;
                this.X = i - vw5Var.a;
                float f = iArr[1] - vw5Var.b;
                this.Y = f;
                if (!this.c0) {
                    this.c0 = true;
                    this.a0 = f;
                    if (this.U != null) {
                        float height = f + this.M.getHeight() + this.U.getHeight();
                        int height2 = br8Var.getHeight();
                        vw5 vw5Var2 = this.r;
                        if (height > ((height2 - vw5Var2.b) - vw5Var2.d) - bm.M(66.0f)) {
                            int height3 = br8Var.getHeight();
                            vw5 vw5Var3 = this.r;
                            this.a0 = ((((height3 - vw5Var3.b) - vw5Var3.d) - bm.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                        }
                    }
                    int X1 = this.K.X1(this.Q);
                    this.K.W1(X1);
                    float V1 = this.K.V1(X1);
                    float f2 = this.Y;
                    this.b0 = f2;
                    float f3 = (int) V1;
                    float f4 = f2 + f3;
                    int height4 = br8Var.getHeight();
                    vw5 vw5Var4 = this.r;
                    int M = ((height4 - vw5Var4.b) - vw5Var4.d) - bm.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = br8Var.getHeight();
                        vw5 vw5Var5 = this.r;
                        this.b0 = ((((height5 - vw5Var5.b) - vw5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.S != null) {
                        float height6 = this.b0 + f3 + r3.getHeight();
                        int height7 = br8Var.getHeight();
                        vw5 vw5Var6 = this.r;
                        if (height6 > (((height7 - vw5Var6.b) - vw5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                            int height8 = br8Var.getHeight();
                            vw5 vw5Var7 = this.r;
                            this.b0 = (((((height8 - vw5Var7.b) - vw5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - r1) - this.S.getHeight();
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
                br8 br8Var = this.c;
                int height2 = br8Var.getHeight();
                vw5 vw5Var = this.r;
                if (height > ((height2 - vw5Var.b) - vw5Var.d) - bm.M(66.0f)) {
                    int height3 = br8Var.getHeight();
                    vw5 vw5Var2 = this.r;
                    this.a0 = ((((height3 - vw5Var2.b) - vw5Var2.d) - bm.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.L.setTranslationX(bm.U1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + X12);
        this.L.setTranslationY(bm.U1(this.Y, this.a0, this.e0 ? 1.0f : this.E));
        ViewGroup viewGroup2 = this.U;
        br8 br8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            dr8 dr8Var = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((X12 + 0.0f) + dr8Var.getLeft())) - bm.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup2.setTranslationX((((X12 + 0.0f) + (dr8Var.d3() ? bm.M(48.0f) : 0)) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = br8Var2.getMeasuredWidth() - (this.U.getX() - X12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - br8Var2.getTop());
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
            cr8 cr8Var = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((X1 + 0.0f) + cr8Var.getLeft())) - bm.M(8.0f)) - this.S.getLeft());
            } else {
                viewGroup3.setTranslationX((((X1 + 0.0f) + (cr8Var.d3() ? bm.M(48.0f) : 0)) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = br8Var2.getMeasuredWidth() - (this.S.getX() - X12);
            this.S.setTranslationY(((this.K.getY() + ((int) V1)) - this.S.getTop()) - br8Var2.getTop());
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
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + bm.M(22.0f)) - br8Var2.getTop()));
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
        bc7 bc7Var = this.n;
        bc7Var.setSelectedTab(positionAnimated);
        bc7Var.setAlpha(this.E);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        br8 br8Var = this.c;
        setContentView(br8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = sv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        br8Var.setSystemUiVisibility(1284);
        bm.m3(br8Var, !eyb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            k3a.d(new hy4((Object) this, (byte) 29));
            this.P = true;
            a(true, null);
        }
    }
}
