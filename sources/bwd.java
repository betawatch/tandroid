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
public final class bwd extends Dialog {
    public float H;
    public final za5 I;
    public final go0 J;
    public hh7 K;
    public boolean L;
    public awd M;
    public ey8 N;
    public vf2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public wk9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final bqd a;
    public boolean a0;
    public final zvd b;
    public float b0;
    public final zvd c;
    public float c0;
    public final zvd d;
    public boolean d0;
    public final yt1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public iw1 g0;
    public final hi7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public r26 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public bwd(Activity activity, bqd bqdVar) {
        super(activity, R.style.TransparentDialog);
        this.n = r26.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = bqdVar;
        zvd zvdVar = new zvd(this, activity, (byte) 0);
        this.b = zvdVar;
        zvdVar.setOnClickListener(new nsa(this, (byte) 26));
        za5 za5Var = new za5();
        this.I = za5Var;
        go0 go0Var = new go0(za5Var, za5Var, za5Var);
        this.J = go0Var;
        go0Var.h = new tne(zvdVar);
        go0Var.i = zvdVar;
        zvd zvdVar2 = new zvd(this, activity, (byte) 1);
        this.c = zvdVar2;
        zvdVar2.setClipToPadding(false);
        zvdVar.addView(zvdVar2, hyg.e(-1, -1, q28.D1));
        yt1 yt1Var = new yt1((byte) 9, activity, this);
        this.e = yt1Var;
        yt1Var.setAdapter(new wp0((byte) 8, activity, this));
        zvdVar2.addView(yt1Var, hyg.e(-1, -1, q28.D1));
        zvd zvdVar3 = new zvd(this, activity, (byte) 2);
        this.d = zvdVar3;
        zvdVar2.addView(zvdVar3, hyg.e(-1, -1, q28.D1));
        hi7 hi7Var = new hi7(activity, bqdVar);
        this.h = hi7Var;
        hi7Var.a(0, oo6.M0(2131743516, null));
        hi7Var.a(1, oo6.M0(2131743517, null));
        zvdVar2.addView(hi7Var, hyg.e(-1, 66, 80));
        hi7Var.setOnTabClick(new sw9(yt1Var, (byte) 25));
        eo0 c = go0Var.c(hi7Var, null, false);
        c.q(d0g.k(bqdVar));
        c.V.e = true;
        c.r(an.M(8.0f));
        c.s(an.M(16.0f));
        hi7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(hi7Var.getColor());
        textView.setText(oo6.M0(2131743518, null));
        textView.setGravity(17);
        zvdVar2.addView(textView, hyg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        zk8 zk8Var = new zk8(this, (byte) 28);
        WeakHashMap weakHashMap = dme.a;
        vle.i(zvdVar, zk8Var);
    }

    public final void a(boolean z, hj8 hj8Var) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.i0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        final byte b = 0;
        final byte b2 = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xvd
            public final /* synthetic */ bwd b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                bwd bwdVar = this.b;
                switch (b3) {
                    case 0:
                        bwdVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        bwdVar.b.invalidate();
                        bwdVar.c.invalidate();
                        bwdVar.e();
                        break;
                    default:
                        bwdVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new oy((Object) this, z, (Object) hj8Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.h0;
        c93 c93Var = c93.h;
        valueAnimator3.setInterpolator(c93Var);
        this.h0.setDuration(j);
        this.h0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xvd
            public final /* synthetic */ bwd b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                bwd bwdVar = this.b;
                switch (b3) {
                    case 0:
                        bwdVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        bwdVar.b.invalidate();
                        bwdVar.c.invalidate();
                        bwdVar.e();
                        break;
                    default:
                        bwdVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.i0.addListener(new tya((byte) 6, this, z));
        this.i0.setDuration((long) (j * 1.5f));
        this.i0.setInterpolator(c93Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        vf2 vf2Var;
        wk9 wk9Var;
        if (z && (wk9Var = this.T) != null && wk9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
            return;
        }
        if (this.e0) {
            return;
        }
        this.e0 = true;
        this.a0 = false;
        yt1 yt1Var = this.e;
        yt1Var.i();
        boolean z2 = yt1Var.getCurrentPosition() == 1;
        if (!z) {
            vf2 vf2Var2 = this.O;
            if (vf2Var2 != null) {
                vf2Var2.setVisibility(0);
                vf2 vf2Var3 = this.O;
                vf2Var3.i6 = -1;
                vf2Var3.invalidate();
            }
        } else if (z2 && (vf2Var = this.O) != null) {
            vf2Var.setVisibility(4);
            this.O.invalidate();
        }
        this.f0 = !z;
        d();
        a(false, new hj8((byte) 18, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.a0) {
            return;
        }
        zvd zvdVar = this.b;
        if (zvdVar.getWidth() > 0) {
            vf2 vf2Var = this.O;
            if (vf2Var != null) {
                int[] iArr = new int[2];
                vf2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                r26 r26Var = this.n;
                this.Y = i - r26Var.a;
                float f = iArr[1] - r26Var.b;
                this.Z = f;
                if (!this.d0) {
                    this.d0 = true;
                    this.b0 = f;
                    if (this.W != null) {
                        float height = f + this.O.getHeight() + this.W.getHeight();
                        int height2 = zvdVar.getHeight();
                        r26 r26Var2 = this.n;
                        if (height > ((height2 - r26Var2.b) - r26Var2.d) - an.M(66.0f)) {
                            int height3 = zvdVar.getHeight();
                            r26 r26Var3 = this.n;
                            this.b0 = ((((height3 - r26Var3.b) - r26Var3.d) - an.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                        }
                    }
                    int j2 = this.M.j2(this.S);
                    this.M.b2(j2);
                    float a2 = this.M.a2(j2);
                    float f2 = this.Z;
                    this.c0 = f2;
                    float f3 = (int) a2;
                    float f4 = f2 + f3;
                    int height4 = zvdVar.getHeight();
                    r26 r26Var4 = this.n;
                    int M = ((height4 - r26Var4.b) - r26Var4.d) - an.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = zvdVar.getHeight();
                        r26 r26Var5 = this.n;
                        this.c0 = ((((height5 - r26Var5.b) - r26Var5.d) - an.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.U != null) {
                        float height6 = this.c0 + f3 + r3.getHeight();
                        int height7 = zvdVar.getHeight();
                        r26 r26Var6 = this.n;
                        if (height6 > (((height7 - r26Var6.b) - r26Var6.d) - an.M(78.0f)) - textView.getHeight()) {
                            int height8 = zvdVar.getHeight();
                            r26 r26Var7 = this.n;
                            this.c0 = (((((height8 - r26Var7.b) - r26Var7.d) - an.M(78.0f)) - textView.getHeight()) - r1) - this.U.getHeight();
                        }
                    }
                }
                e();
            } else {
                this.Z = 0.0f;
                this.Y = 0.0f;
            }
            this.a0 = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        yt1 yt1Var = this.e;
        float positionAnimated = yt1Var.getPositionAnimated();
        float Y1 = an.Y1(positionAnimated, 0, -yt1Var.getWidth());
        float Y12 = an.Y1(positionAnimated, yt1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Z;
                this.b0 = f;
                float height = f + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                zvd zvdVar = this.b;
                int height2 = zvdVar.getHeight();
                r26 r26Var = this.n;
                if (height > ((height2 - r26Var.b) - r26Var.d) - an.M(66.0f)) {
                    int height3 = zvdVar.getHeight();
                    r26 r26Var2 = this.n;
                    this.b0 = ((((height3 - r26Var2.b) - r26Var2.d) - an.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.N.setTranslationX(an.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y12);
        this.N.setTranslationY(an.V1(this.Z, this.b0, this.f0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.W;
        zvd zvdVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            ey8 ey8Var = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + ey8Var.getLeft())) - an.M(8.0f)) - this.W.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (ey8Var.o3() ? an.M(48.0f) : 0)) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = zvdVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - zvdVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = an.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        this.M.setTranslationX(an.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y1);
        this.M.setTranslationY(an.V1(this.Z, this.c0, this.f0 ? 1.0f : this.y));
        if (this.U != null) {
            int j2 = this.M.j2(this.S);
            this.M.b2(j2);
            float a2 = this.M.a2(j2);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            awd awdVar = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + awdVar.getLeft())) - an.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (awdVar.o3() ? an.M(48.0f) : 0)) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = zvdVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) a2)) - this.U.getTop()) - zvdVar2.getTop());
            this.U.setAlpha(this.y);
            float V12 = an.V1(0.75f, 1.0f, this.y);
            this.U.setScaleX(V12);
            this.U.setScaleY(V12);
        }
        if (this.f0) {
            this.N.setAlpha(this.y);
            this.M.setAlpha(this.y);
        }
        if (this.T != null) {
            float max = Y12 + Math.max(0.0f, ((this.N.getBoundsLeft() + this.N.getBoundsRight()) / 2.0f) - (this.T.getWidth() * 0.8f));
            this.T.setTranslationX(max);
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + an.M(22.0f)) - zvdVar2.getTop()));
            this.T.setAlpha(this.y);
            View windowView = this.T.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.y);
        hi7 hi7Var = this.h;
        hi7Var.setSelectedTab(positionAnimated);
        hi7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        zvd zvdVar = this.b;
        setContentView(zvdVar, layoutParams);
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
        zvdVar.setSystemUiVisibility(1284);
        an.o3(zvdVar, !fqd.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            jba.d(new thb(this, (byte) 9));
            this.R = true;
            a(true, null);
        }
    }
}
