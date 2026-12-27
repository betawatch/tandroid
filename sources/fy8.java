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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fy8 extends Dialog {
    public float H;
    public float I;
    public final za5 J;
    public final go0 K;
    public hh7 L;
    public boolean M;
    public dy8 N;
    public ey8 O;
    public vf2 P;
    public float Q;
    public float R;
    public boolean S;
    public byte[] T;
    public wk9 U;
    public ViewGroup V;
    public float W;
    public ViewGroup X;
    public float Y;
    public boolean Z;
    public final Activity a;
    public float a0;
    public final bqd b;
    public float b0;
    public final cy8 c;
    public boolean c0;
    public final cy8 d;
    public float d0;
    public final cy8 e;
    public float e0;
    public final yt1 f;
    public boolean f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public iw1 i0;
    public ValueAnimator j0;
    public ValueAnimator k0;
    public final hi7 n;
    public r26 r;
    public Bitmap s;
    public BitmapShader w;
    public Paint x;
    public Matrix y;

    public fy8(Activity activity, bqd bqdVar) {
        super(activity, R.style.TransparentDialog);
        this.r = r26.e;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.W = -1.0f;
        this.Y = -1.0f;
        this.g0 = false;
        this.a = activity;
        this.b = bqdVar;
        cy8 cy8Var = new cy8(this, activity, (byte) 0);
        this.c = cy8Var;
        cy8Var.setOnClickListener(new nw6(this, (byte) 28));
        za5 za5Var = new za5();
        this.J = za5Var;
        go0 go0Var = new go0(za5Var, za5Var, za5Var);
        this.K = go0Var;
        go0Var.h = new tne(cy8Var);
        go0Var.i = cy8Var;
        cy8 cy8Var2 = new cy8(this, activity, (byte) 1);
        this.d = cy8Var2;
        cy8Var2.setClipToPadding(false);
        cy8Var.addView(cy8Var2, hyg.e(-1, -1, q28.D1));
        yt1 yt1Var = new yt1((byte) 6, activity, this);
        this.f = yt1Var;
        yt1Var.setAdapter(new wp0((byte) 4, activity, this));
        cy8Var2.addView(yt1Var, hyg.e(-1, -1, q28.D1));
        cy8 cy8Var3 = new cy8(this, activity, (byte) 2);
        this.e = cy8Var3;
        cy8Var2.addView(cy8Var3, hyg.e(-1, -1, q28.D1));
        hi7 hi7Var = new hi7(activity, bqdVar);
        this.n = hi7Var;
        hi7Var.a(0, oo6.M0(2131746732, null));
        hi7Var.a(1, oo6.M0(2131746731, null));
        cy8Var2.addView(hi7Var, hyg.e(-1, 66, 80));
        hi7Var.setOnTabClick(new sh7(yt1Var, (byte) 17));
        eo0 c = go0Var.c(hi7Var, null, false);
        c.q(d0g.k(bqdVar));
        c.V.e = true;
        c.r(an.M(8.0f));
        c.s(an.M(16.0f));
        hi7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.h = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(hi7Var.getColor());
        textView.setText(oo6.M0(2131746733, null));
        textView.setGravity(17);
        cy8Var2.addView(textView, hyg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        zk8 zk8Var = new zk8(this, (byte) 5);
        WeakHashMap weakHashMap = dme.a;
        vle.i(cy8Var, zk8Var);
    }

    public final void a(boolean z, xx8 xx8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yx8
            public final /* synthetic */ fy8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                fy8 fy8Var = this.b;
                switch (b3) {
                    case 0:
                        fy8Var.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        fy8Var.c.invalidate();
                        fy8Var.d.invalidate();
                        dy8 dy8Var = fy8Var.N;
                        if (dy8Var != null) {
                            dy8Var.invalidate();
                        }
                        fy8Var.e();
                        break;
                    default:
                        fy8Var.I = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.j0.addListener(new oy((Object) this, z, (Object) xx8Var, (byte) 7));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.j0;
        c93 c93Var = c93.h;
        valueAnimator3.setInterpolator(c93Var);
        this.j0.setDuration(j);
        this.j0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        this.k0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yx8
            public final /* synthetic */ fy8 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                fy8 fy8Var = this.b;
                switch (b3) {
                    case 0:
                        fy8Var.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        fy8Var.c.invalidate();
                        fy8Var.d.invalidate();
                        dy8 dy8Var = fy8Var.N;
                        if (dy8Var != null) {
                            dy8Var.invalidate();
                        }
                        fy8Var.e();
                        break;
                    default:
                        fy8Var.I = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.k0.addListener(new op4((byte) 22, this, z));
        this.k0.setDuration((long) (j * 1.5f));
        this.k0.setInterpolator(c93Var);
        this.k0.start();
    }

    public final void b(boolean z) {
        vf2 vf2Var;
        wk9 wk9Var;
        if (z && (wk9Var = this.U) != null && wk9Var.getReactionsWindow() != null && !this.U.getReactionsWindow().r) {
            this.U.b();
            return;
        }
        if (this.g0) {
            return;
        }
        this.g0 = true;
        this.c0 = false;
        yt1 yt1Var = this.f;
        yt1Var.i();
        boolean z2 = yt1Var.getCurrentPosition() == 1;
        if (!z) {
            vf2 vf2Var2 = this.P;
            if (vf2Var2 != null) {
                vf2Var2.setVisibility(0);
                vf2 vf2Var3 = this.P;
                vf2Var3.j6 = null;
                vf2Var3.invalidate();
            }
        } else if (z2 && (vf2Var = this.P) != null) {
            vf2Var.setVisibility(4);
            this.P.invalidate();
        }
        this.h0 = !z;
        d();
        a(false, new xx8(this, z2));
        this.c.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.c0) {
            return;
        }
        cy8 cy8Var = this.c;
        if (cy8Var.getWidth() > 0) {
            vf2 vf2Var = this.P;
            if (vf2Var != null) {
                int[] iArr = new int[2];
                vf2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                r26 r26Var = this.r;
                this.a0 = i - r26Var.a;
                float f = iArr[1] - r26Var.b;
                this.b0 = f;
                if (!this.f0) {
                    this.f0 = true;
                    this.d0 = f;
                    if (this.X != null) {
                        float height = f + this.P.getHeight() + this.X.getHeight();
                        int height2 = cy8Var.getHeight();
                        r26 r26Var2 = this.r;
                        if (height > ((height2 - r26Var2.b) - r26Var2.d) - an.M(66.0f)) {
                            int height3 = cy8Var.getHeight();
                            r26 r26Var3 = this.r;
                            this.d0 = ((((height3 - r26Var3.b) - r26Var3.d) - an.M(66.0f)) - this.P.getHeight()) - this.X.getHeight();
                        }
                    }
                    int c2 = this.N.c2(this.T);
                    this.N.b2(c2);
                    float a2 = this.N.a2(c2);
                    float f2 = this.b0;
                    this.e0 = f2;
                    float f3 = (int) a2;
                    float f4 = f2 + f3;
                    int height4 = cy8Var.getHeight();
                    r26 r26Var4 = this.r;
                    int M = ((height4 - r26Var4.b) - r26Var4.d) - an.M(78.0f);
                    TextView textView = this.h;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = cy8Var.getHeight();
                        r26 r26Var5 = this.r;
                        this.e0 = ((((height5 - r26Var5.b) - r26Var5.d) - an.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.V != null) {
                        float height6 = this.e0 + f3 + r3.getHeight();
                        int height7 = cy8Var.getHeight();
                        r26 r26Var6 = this.r;
                        if (height6 > (((height7 - r26Var6.b) - r26Var6.d) - an.M(78.0f)) - textView.getHeight()) {
                            int height8 = cy8Var.getHeight();
                            r26 r26Var7 = this.r;
                            this.e0 = (((((height8 - r26Var7.b) - r26Var7.d) - an.M(78.0f)) - textView.getHeight()) - r1) - this.V.getHeight();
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
        yt1 yt1Var = this.f;
        float positionAnimated = yt1Var.getPositionAnimated();
        float Y1 = an.Y1(positionAnimated, 0, -yt1Var.getWidth());
        float Y12 = an.Y1(positionAnimated, yt1Var.getWidth(), 0);
        if (this.c0) {
            ViewGroup viewGroup = this.X;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.b0;
                this.d0 = f;
                float height = f + this.P.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                cy8 cy8Var = this.c;
                int height2 = cy8Var.getHeight();
                r26 r26Var = this.r;
                if (height > ((height2 - r26Var.b) - r26Var.d) - an.M(66.0f)) {
                    int height3 = cy8Var.getHeight();
                    r26 r26Var2 = this.r;
                    this.d0 = ((((height3 - r26Var2.b) - r26Var2.d) - an.M(66.0f)) - this.P.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.O.setTranslationX(an.V1(this.a0, 0.0f, this.h0 ? 1.0f : this.H) + Y12);
        this.O.setTranslationY(an.V1(this.b0, this.d0, this.h0 ? 1.0f : this.H));
        ViewGroup viewGroup2 = this.X;
        cy8 cy8Var2 = this.e;
        if (viewGroup2 != null) {
            boolean z = this.M;
            ey8 ey8Var = this.O;
            if (z) {
                viewGroup2.setTranslationX(((this.O.getPollButtonsLeft() + ((Y12 + 0.0f) + ey8Var.getLeft())) - an.M(8.0f)) - this.X.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (ey8Var.o3() ? an.M(48.0f) : 0)) + this.O.getLeft()) - this.X.getLeft());
            }
            this.Y = cy8Var2.getMeasuredWidth() - (this.X.getX() - Y12);
            this.X.setTranslationY(((this.O.getY() + this.O.getHeight()) - this.X.getTop()) - cy8Var2.getTop());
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
            dy8 dy8Var = this.N;
            if (z2) {
                viewGroup3.setTranslationX(((this.N.getPollButtonsLeft() + ((Y1 + 0.0f) + dy8Var.getLeft())) - an.M(8.0f)) - this.V.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (dy8Var.o3() ? an.M(48.0f) : 0)) + this.N.getLeft()) - this.V.getLeft());
            }
            this.W = cy8Var2.getMeasuredWidth() - (this.V.getX() - Y12);
            this.V.setTranslationY(((this.N.getY() + ((int) a2)) - this.V.getTop()) - cy8Var2.getTop());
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
            this.U.setTranslationY(Math.max(0.0f, ((this.O.getY() - this.U.getHeight()) + an.M(22.0f)) - cy8Var2.getTop()));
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
        hi7 hi7Var = this.n;
        hi7Var.setSelectedTab(positionAnimated);
        hi7Var.setAlpha(this.H);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        cy8 cy8Var = this.c;
        setContentView(cy8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = q28.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        an.m(attributes);
        window.setAttributes(attributes);
        cy8Var.setSystemUiVisibility(1284);
        an.o3(cy8Var, !fqd.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            jba.d(new i35((Object) this, (byte) 29));
            this.S = true;
            a(true, null);
        }
    }
}
