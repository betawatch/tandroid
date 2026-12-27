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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fz8 extends Dialog {
    public float H;
    public float I;
    public final ab5 J;
    public final go0 K;
    public vh7 L;
    public boolean M;
    public dz8 N;
    public ez8 O;
    public wf2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public vl9 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final krd b;
    public float b0;
    public final cz8 c;
    public boolean c0;
    public final cz8 d;
    public float d0;
    public final cz8 e;
    public float e0;
    public final zt1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public jw1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final vi7 n;
    public t26 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public fz8(Activity activity, krd krdVar) {
        super(activity, R.style.TransparentDialog);
        this.r = t26.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = krdVar;
        cz8 cz8Var = new cz8(this, activity, (byte) 0);
        this.c = cz8Var;
        cz8Var.setOnClickListener(new pw6(this, (byte) 28));
        ab5 ab5Var = new ab5();
        this.J = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.K = go0Var;
        go0Var.h = new ipe(cz8Var);
        go0Var.i = cz8Var;
        cz8 cz8Var2 = new cz8(this, activity, (byte) 1);
        this.d = cz8Var2;
        cz8Var2.setClipToPadding(false);
        cz8Var.addView(cz8Var2, tzg.e(-1, -1, e38.D1));
        zt1 zt1Var = new zt1((byte) 6, activity, this);
        this.f = zt1Var;
        zt1Var.setAdapter(new wp0((byte) 4, activity, this));
        cz8Var2.addView(zt1Var, tzg.e(-1, -1, e38.D1));
        cz8 cz8Var3 = new cz8(this, activity, (byte) 2);
        this.e = cz8Var3;
        cz8Var2.addView(cz8Var3, tzg.e(-1, -1, e38.D1));
        vi7 vi7Var = new vi7(activity, krdVar);
        this.n = vi7Var;
        vi7Var.a(0, qo6.M0(2131746732, null));
        vi7Var.a(1, qo6.M0(2131746731, null));
        cz8Var2.addView(vi7Var, tzg.e(-1, 66, 80));
        vi7Var.setOnTabClick(new gi7(zt1Var, (byte) 17));
        eo0 c = go0Var.c(vi7Var, null, false);
        c.q(r1g.k(krdVar));
        c.V.e = true;
        c.r(an.M(8.0f));
        c.s(an.M(16.0f));
        vi7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(vi7Var.getColor());
        textView.setText(qo6.M0(2131746733, null));
        textView.setGravity(17);
        cz8Var2.addView(textView, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        zl8 zl8Var = new zl8(this, (byte) 5);
        WeakHashMap weakHashMap = sne.a;
        kne.i(cz8Var, zl8Var);
    }

    public final void a(boolean z, xy8 xy8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yy8
            public final /* synthetic */ fz8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                fz8 fz8Var = this.b;
                switch (b3) {
                    case 0:
                        fz8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        fz8Var.c.invalidate();
                        fz8Var.d.invalidate();
                        dz8 dz8Var = fz8Var.N;
                        if (dz8Var != null) {
                            dz8Var.invalidate();
                        }
                        fz8Var.e();
                        break;
                    default:
                        fz8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.j0.addListener(new oy((Object) this, z, (Object) xy8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.j0;
        d93 d93Var = d93.h;
        valueAnimator3.setInterpolator(d93Var);
        this.j0.setDuration(j);
        this.j0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yy8
            public final /* synthetic */ fz8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                fz8 fz8Var = this.b;
                switch (b3) {
                    case 0:
                        fz8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        fz8Var.c.invalidate();
                        fz8Var.d.invalidate();
                        dz8 dz8Var = fz8Var.N;
                        if (dz8Var != null) {
                            dz8Var.invalidate();
                        }
                        fz8Var.e();
                        break;
                    default:
                        fz8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.k0.addListener(new pp4((byte) 22, this, z));
        this.k0.setDuration((long) (j * 1.5f));
        this.k0.setInterpolator(d93Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        wf2 wf2Var;
        vl9 vl9Var;
        if (z && (vl9Var = this.U) != null && vl9Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
            return;
        }
        if (this.g0) {
            return;
        }
        this.g0 = true;
        this.c0 = false;
        zt1 zt1Var = this.f;
        zt1Var.i();
        boolean z2 = zt1Var.getCurrentPosition() == 1;
        if (!z) {
            wf2 wf2Var2 = this.P;
            if (wf2Var2 != null) {
                wf2Var2.setVisibility(0);
                wf2 wf2Var3 = this.P;
                wf2Var3.j6 = null;
                wf2Var3.invalidate();
            }
        } else if (z2 && (wf2Var = this.P) != null) {
            wf2Var.setVisibility(4);
            this.P.invalidate();
        }
        this.h0 = !z;
        d();
        a(false, new xy8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.c0) {
            return;
        }
        cz8 cz8Var = this.c;
        if (cz8Var.getWidth() > 0) {
            wf2 wf2Var = this.P;
            if (wf2Var != null) {
                int[] iArr = new int[2];
                wf2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                t26 t26Var = this.r;
                this.a0 = i - t26Var.a;
                float f = iArr[1] - t26Var.b;
                this.b0 = f;
                if (!this.f0) {
                    this.f0 = true;
                    this.d0 = f;
                    if (this.X != null) {
                        float height = f + this.P.getHeight() + this.X.getHeight();
                        int height2 = cz8Var.getHeight();
                        t26 t26Var2 = this.r;
                        if (height > ((height2 - t26Var2.b) - t26Var2.d) - an.M(66.0f)) {
                            int height3 = cz8Var.getHeight();
                            t26 t26Var3 = this.r;
                            this.d0 = ((((height3 - t26Var3.b) - t26Var3.d) - an.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                        }
                    }
                    int c2 = this.N.c2(this.T);
                    this.N.b2(c2);
                    float a2 = this.N.a2(c2);
                    float f2 = this.b0;
                    this.e0 = f2;
                    float f3 = (int) a2;
                    float f4 = f2 + f3;
                    int height4 = cz8Var.getHeight();
                    t26 t26Var4 = this.r;
                    int M = ((height4 - t26Var4.b) - t26Var4.d) - an.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = cz8Var.getHeight();
                        t26 t26Var5 = this.r;
                        this.e0 = ((((height5 - t26Var5.b) - t26Var5.d) - an.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.V != null) {
                        float height6 = this.e0 + f3 + r3.getHeight();
                        int height7 = cz8Var.getHeight();
                        t26 t26Var6 = this.r;
                        if (height6 > (((height7 - t26Var6.b) - t26Var6.d) - an.M(78.0f)) - textView.getHeight()) {
                            int height8 = cz8Var.getHeight();
                            t26 t26Var7 = this.r;
                            this.e0 = (((((height8 - t26Var7.b) - t26Var7.d) - an.M(78.0f)) - textView.getHeight()) - r1) - this.V.getHeight();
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
        zt1 zt1Var = this.f;
        float positionAnimated = zt1Var.getPositionAnimated();
        float Y1 = an.Y1(positionAnimated, 0, -zt1Var.getWidth());
        float Y12 = an.Y1(positionAnimated, zt1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.b0;
                this.d0 = f;
                float height = f + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                cz8 cz8Var = this.c;
                int height2 = cz8Var.getHeight();
                t26 t26Var = this.r;
                if (height > ((height2 - t26Var.b) - t26Var.d) - an.M(66.0f)) {
                    int height3 = cz8Var.getHeight();
                    t26 t26Var2 = this.r;
                    this.d0 = ((((height3 - t26Var2.b) - t26Var2.d) - an.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.O.setTranslationX(an.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y12);
        this.O.setTranslationY(an.V1(this.b0, this.d0, this.h0 ? 1.0f : this.H));
        ViewGroup viewGroup2 = this.X;
        cz8 cz8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            ez8 ez8Var = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + ez8Var.getLeft())) - an.M(8.0f)) - this.X.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (ez8Var.o3() ? an.M(48.0f) : 0)) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = cz8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - cz8Var2.getTop());
            this.X.setAlpha(this.H);
            float V1 = an.V1(0.75f, 1.0f, this.H);
            this.X.setScaleX(V1);
            this.X.setScaleY(V1);
        }
        this.N.setTranslationX(an.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y1);
        this.N.setTranslationY(an.V1(this.b0, this.e0, this.h0 ? 1.0f : this.H));
        if (this.V != null) {
            int c2 = this.N.c2(this.T);
            this.N.b2(c2);
            float a2 = this.N.a2(c2);
            boolean z2 = this.M;
            ViewGroup viewGroup3 = this.V;
            dz8 dz8Var = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + dz8Var.getLeft())) - an.M(8.0f)) - this.V.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (dz8Var.o3() ? an.M(48.0f) : 0)) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = cz8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) a2)) - this.V.getTop()) - cz8Var2.getTop());
            this.V.setAlpha(this.H);
            float V12 = an.V1(0.75f, 1.0f, this.H);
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
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + an.M(22.0f)) - cz8Var2.getTop()));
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
        vi7 vi7Var = this.n;
        vi7Var.setSelectedTab(positionAnimated);
        vi7Var.setAlpha(this.H);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        cz8 cz8Var = this.c;
        setContentView(cz8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = e38.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        an.m(attributes);
        window.setAttributes(attributes);
        cz8Var.setSystemUiVisibility(1284);
        an.o3(cz8Var, !ord.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            ica.d(new j35((Object) this, (byte) 29));
            this.S = true;
            a(true, null);
        }
    }
}
