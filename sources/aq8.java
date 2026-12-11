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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aq8 extends Dialog {
    public float E;
    public float F;
    public final r45 G;
    public final tm0 H;
    public ca7 I;
    public boolean J;
    public yp8 K;
    public zp8 L;
    public td2 M;
    public float N;
    public float O;
    public boolean P;
    public byte[] Q;
    public ec9 R;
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
    public final ewb b;
    public float b0;
    public final xp8 c;
    public boolean c0;
    public final xp8 d;
    public boolean d0;
    public final xp8 e;
    public boolean e0;
    public final rs1 f;
    public av1 f0;
    public ValueAnimator g0;
    public final TextView h;
    public ValueAnimator h0;
    public final cb7 n;
    public xv5 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public aq8(Activity activity, ewb ewbVar) {
        super(activity, R.style.TransparentDialog);
        this.r = xv5.e;
        this.N = 0.0f;
        this.O = 0.0f;
        this.T = -1.0f;
        this.V = -1.0f;
        this.d0 = false;
        this.a = activity;
        this.b = ewbVar;
        xp8 xp8Var = new xp8(this, activity, (byte) 0);
        this.c = xp8Var;
        xp8Var.setOnClickListener(new fb7(this, (byte) 25));
        r45 r45Var = new r45();
        this.G = r45Var;
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.H = tm0Var;
        tm0Var.h = new frc(xp8Var);
        tm0Var.i = xp8Var;
        xp8 xp8Var2 = new xp8(this, activity, (byte) 1);
        this.d = xp8Var2;
        xp8Var2.setClipToPadding(false);
        xp8Var.addView(xp8Var2, b1f.e(-1, -1, ru7.D1));
        rs1 rs1Var = new rs1((byte) 6, activity, this);
        this.f = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 4, activity, this));
        xp8Var2.addView(rs1Var, b1f.e(-1, -1, ru7.D1));
        xp8 xp8Var3 = new xp8(this, activity, (byte) 2);
        this.e = xp8Var3;
        xp8Var2.addView(xp8Var3, b1f.e(-1, -1, ru7.D1));
        cb7 cb7Var = new cb7(activity, ewbVar);
        this.n = cb7Var;
        cb7Var.a(0, jh6.M0(2131746826, null));
        cb7Var.a(1, jh6.M0(2131746825, null));
        xp8Var2.addView(cb7Var, b1f.e(-1, 66, 80));
        cb7Var.setOnTabClick(new vn7(rs1Var, (byte) 15));
        rm0 c = tm0Var.c(cb7Var, null, false);
        c.q(o2e.k(ewbVar));
        c.T.e = true;
        c.r(am.M(8.0f));
        c.s(am.M(16.0f));
        cb7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(cb7Var.getColor());
        textView.setText(jh6.M0(2131746827, null));
        textView.setGravity(17);
        xp8Var2.addView(textView, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        w64 w64Var = new w64((Object) this, (byte) 27);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(xp8Var, w64Var);
    }

    public final void a(boolean z, sp8 sp8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: tp8
            public final /* synthetic */ aq8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                aq8 aq8Var = this.b;
                switch (b3) {
                    case 0:
                        aq8Var.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        aq8Var.c.invalidate();
                        aq8Var.d.invalidate();
                        yp8 yp8Var = aq8Var.K;
                        if (yp8Var != null) {
                            yp8Var.invalidate();
                        }
                        aq8Var.e();
                        break;
                    default:
                        aq8Var.F = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.g0.addListener(new mx((Object) this, z, (Object) sp8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.g0;
        r63 r63Var = r63.h;
        valueAnimator3.setInterpolator(r63Var);
        this.g0.setDuration(j);
        this.g0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.h0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: tp8
            public final /* synthetic */ aq8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                aq8 aq8Var = this.b;
                switch (b3) {
                    case 0:
                        aq8Var.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        aq8Var.c.invalidate();
                        aq8Var.d.invalidate();
                        yp8 yp8Var = aq8Var.K;
                        if (yp8Var != null) {
                            yp8Var.invalidate();
                        }
                        aq8Var.e();
                        break;
                    default:
                        aq8Var.F = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new ri4((byte) 23, this, z));
        this.h0.setDuration((long) (j * 1.5f));
        this.h0.setInterpolator(r63Var);
        this.h0.start();
    }

    public final void b(boolean z) {
        td2 td2Var;
        ec9 ec9Var;
        if (z && (ec9Var = this.R) != null && ec9Var.getReactionsWindow() != null && !this.R.getReactionsWindow().r) {
            this.R.b();
            return;
        }
        if (this.d0) {
            return;
        }
        this.d0 = true;
        this.Z = false;
        rs1 rs1Var = this.f;
        rs1Var.h();
        boolean z2 = rs1Var.getCurrentPosition() == 1;
        if (!z) {
            td2 td2Var2 = this.M;
            if (td2Var2 != null) {
                td2Var2.setVisibility(0);
                td2 td2Var3 = this.M;
                td2Var3.f6 = null;
                td2Var3.invalidate();
            }
        } else if (z2 && (td2Var = this.M) != null) {
            td2Var.setVisibility(4);
            this.M.invalidate();
        }
        this.e0 = !z;
        d();
        a(false, new sp8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.Z) {
            return;
        }
        xp8 xp8Var = this.c;
        if (xp8Var.getWidth() > 0) {
            td2 td2Var = this.M;
            if (td2Var != null) {
                int[] iArr = new int[2];
                td2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                xv5 xv5Var = this.r;
                this.X = i - xv5Var.a;
                float f = iArr[1] - xv5Var.b;
                this.Y = f;
                if (!this.c0) {
                    this.c0 = true;
                    this.a0 = f;
                    if (this.U != null) {
                        float height = f + this.M.getHeight() + this.U.getHeight();
                        int height2 = xp8Var.getHeight();
                        xv5 xv5Var2 = this.r;
                        if (height > ((height2 - xv5Var2.b) - xv5Var2.d) - am.M(66.0f)) {
                            int height3 = xp8Var.getHeight();
                            xv5 xv5Var3 = this.r;
                            this.a0 = ((((height3 - xv5Var3.b) - xv5Var3.d) - am.M(66.0f)) - this.M.getHeight()) - this.U.getHeight();
                        }
                    }
                    int a2 = this.K.a2(this.Q);
                    this.K.Z1(a2);
                    float Y1 = this.K.Y1(a2);
                    float f2 = this.Y;
                    this.b0 = f2;
                    float f3 = (int) Y1;
                    float f4 = f2 + f3;
                    int height4 = xp8Var.getHeight();
                    xv5 xv5Var4 = this.r;
                    int M = ((height4 - xv5Var4.b) - xv5Var4.d) - am.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = xp8Var.getHeight();
                        xv5 xv5Var5 = this.r;
                        this.b0 = ((((height5 - xv5Var5.b) - xv5Var5.d) - am.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.S != null) {
                        float height6 = this.b0 + f3 + r3.getHeight();
                        int height7 = xp8Var.getHeight();
                        xv5 xv5Var6 = this.r;
                        if (height6 > (((height7 - xv5Var6.b) - xv5Var6.d) - am.M(78.0f)) - textView.getHeight()) {
                            int height8 = xp8Var.getHeight();
                            xv5 xv5Var7 = this.r;
                            this.b0 = (((((height8 - xv5Var7.b) - xv5Var7.d) - am.M(78.0f)) - textView.getHeight()) - r1) - this.S.getHeight();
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
        float X1 = am.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = am.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.Z) {
            ViewGroup viewGroup = this.U;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Y;
                this.a0 = f;
                float height = f + this.M.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                xp8 xp8Var = this.c;
                int height2 = xp8Var.getHeight();
                xv5 xv5Var = this.r;
                if (height > ((height2 - xv5Var.b) - xv5Var.d) - am.M(66.0f)) {
                    int height3 = xp8Var.getHeight();
                    xv5 xv5Var2 = this.r;
                    this.a0 = ((((height3 - xv5Var2.b) - xv5Var2.d) - am.M(66.0f)) - this.M.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.L.setTranslationX(am.U1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + X12);
        this.L.setTranslationY(am.U1(this.Y, this.a0, this.e0 ? 1.0f : this.E));
        ViewGroup viewGroup2 = this.U;
        xp8 xp8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.J;
            zp8 zp8Var = this.L;
            if (z) {
                viewGroup2.setTranslationX(((this.L.getPollButtonsLeft() + ((X12 + 0.0f) + zp8Var.getLeft())) - am.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup2.setTranslationX((((X12 + 0.0f) + (zp8Var.d3() ? am.M(48.0f) : 0)) + this.L.getLeft()) - this.U.getLeft());
            }
            this.V = xp8Var2.getMeasuredWidth() - (this.U.getX() - X12);
            this.U.setTranslationY(((this.L.getY() + this.L.getHeight()) - this.U.getTop()) - xp8Var2.getTop());
            this.U.setAlpha(this.E);
            float U1 = am.U1(0.75f, 1.0f, this.E);
            this.U.setScaleX(U1);
            this.U.setScaleY(U1);
        }
        this.K.setTranslationX(am.U1(this.X, 0.0f, this.e0 ? 1.0f : this.E) + X1);
        this.K.setTranslationY(am.U1(this.Y, this.b0, this.e0 ? 1.0f : this.E));
        if (this.S != null) {
            int a2 = this.K.a2(this.Q);
            this.K.Z1(a2);
            float Y1 = this.K.Y1(a2);
            boolean z2 = this.J;
            ViewGroup viewGroup3 = this.S;
            yp8 yp8Var = this.K;
            if (z2) {
                viewGroup3.setTranslationX(((this.K.getPollButtonsLeft() + ((X1 + 0.0f) + yp8Var.getLeft())) - am.M(8.0f)) - this.S.getLeft());
            } else {
                viewGroup3.setTranslationX((((X1 + 0.0f) + (yp8Var.d3() ? am.M(48.0f) : 0)) + this.K.getLeft()) - this.S.getLeft());
            }
            this.T = xp8Var2.getMeasuredWidth() - (this.S.getX() - X12);
            this.S.setTranslationY(((this.K.getY() + ((int) Y1)) - this.S.getTop()) - xp8Var2.getTop());
            this.S.setAlpha(this.E);
            float U12 = am.U1(0.75f, 1.0f, this.E);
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
            this.R.setTranslationY(Math.max(0.0f, ((this.L.getY() - this.R.getHeight()) + am.M(22.0f)) - xp8Var2.getTop()));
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
        cb7 cb7Var = this.n;
        cb7Var.setSelectedTab(positionAnimated);
        cb7Var.setAlpha(this.E);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        xp8 xp8Var = this.c;
        setContentView(xp8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ru7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        am.m(attributes);
        window.setAttributes(attributes);
        xp8Var.setSystemUiVisibility(1284);
        am.m3(xp8Var, !jwb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (am.N1(getContext())) {
            super.show();
            a2a.d(new qx4((Object) this, (byte) 29));
            this.P = true;
            a(true, null);
        }
    }
}
