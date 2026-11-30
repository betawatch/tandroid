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
public final class ixb extends Dialog {
    public float E;
    public final f15 F;
    public final ll0 G;
    public a77 H;
    public boolean I;
    public gxb J;
    public tl8 K;
    public fc2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public w79 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final trb a;
    public boolean a0;
    public final fxb b;
    public boolean b0;
    public final fxb c;
    public boolean c0;
    public final fxb d;
    public vt1 d0;
    public final kr1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final z77 h;
    public os5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public ixb(Activity activity, trb trbVar) {
        super(activity, R.style.TransparentDialog);
        this.n = os5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = trbVar;
        fxb fxbVar = new fxb(this, activity, (byte) 0);
        this.b = fxbVar;
        fxbVar.setOnClickListener(new iwa(this, (byte) 18));
        f15 f15Var = new f15();
        this.F = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.G = ll0Var;
        ll0Var.h = new xmc(fxbVar);
        ll0Var.i = fxbVar;
        fxb fxbVar2 = new fxb(this, activity, (byte) 1);
        this.c = fxbVar2;
        fxbVar2.setClipToPadding(false);
        fxbVar.addView(fxbVar2, rwe.e(-1, -1, lq7.D1));
        kr1 kr1Var = new kr1((byte) 9, activity, this);
        this.e = kr1Var;
        kr1Var.setAdapter(new bn0((byte) 8, activity, this));
        fxbVar2.addView(kr1Var, rwe.e(-1, -1, lq7.D1));
        fxb fxbVar3 = new fxb(this, activity, (byte) 2);
        this.d = fxbVar3;
        fxbVar2.addView(fxbVar3, rwe.e(-1, -1, lq7.D1));
        z77 z77Var = new z77(activity, trbVar);
        this.h = z77Var;
        z77Var.a(0, xd6.M0(2131743714, null));
        z77Var.a(1, xd6.M0(2131743715, null));
        fxbVar2.addView(z77Var, rwe.e(-1, 66, 80));
        z77Var.setOnTabClick(new hl9(kr1Var, (byte) 21));
        jl0 c = ll0Var.c(z77Var, null, false);
        c.q(cyd.k(trbVar));
        c.S.e = true;
        c.r(hl.M(8.0f));
        c.s(hl.M(16.0f));
        z77Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(z77Var.getColor());
        textView.setText(xd6.M0(2131743716, null));
        textView.setGravity(17);
        fxbVar2.addView(textView, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        es8 es8Var = new es8(this, (byte) 24);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(fxbVar, es8Var);
    }

    public final void a(boolean z, x68 x68Var) {
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        final byte b = 0;
        final byte b2 = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cxb
            public final /* synthetic */ ixb b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                ixb ixbVar = this.b;
                switch (b3) {
                    case 0:
                        ixbVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ixbVar.b.invalidate();
                        ixbVar.c.invalidate();
                        ixbVar.e();
                        break;
                    default:
                        ixbVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.e0.addListener(new qw((Object) this, z, (Object) x68Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.e0;
        v43 v43Var = v43.h;
        valueAnimator3.setInterpolator(v43Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cxb
            public final /* synthetic */ ixb b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                ixb ixbVar = this.b;
                switch (b3) {
                    case 0:
                        ixbVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        ixbVar.b.invalidate();
                        ixbVar.c.invalidate();
                        ixbVar.e();
                        break;
                    default:
                        ixbVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.f0.addListener(new a5a((byte) 8, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(v43Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        fc2 fc2Var;
        w79 w79Var;
        if (z && (w79Var = this.Q) != null && w79Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
            return;
        }
        if (this.b0) {
            return;
        }
        this.b0 = true;
        this.X = false;
        kr1 kr1Var = this.e;
        kr1Var.j();
        boolean z2 = kr1Var.getCurrentPosition() == 1;
        if (!z) {
            fc2 fc2Var2 = this.L;
            if (fc2Var2 != null) {
                fc2Var2.setVisibility(0);
                fc2 fc2Var3 = this.L;
                fc2Var3.c6 = -1;
                fc2Var3.invalidate();
            }
        } else if (z2 && (fc2Var = this.L) != null) {
            fc2Var.setVisibility(4);
            this.L.invalidate();
        }
        this.c0 = !z;
        d();
        a(false, new x68((byte) 22, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.X) {
            return;
        }
        fxb fxbVar = this.b;
        if (fxbVar.getWidth() > 0) {
            fc2 fc2Var = this.L;
            if (fc2Var != null) {
                int[] iArr = new int[2];
                fc2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                os5 os5Var = this.n;
                this.V = i - os5Var.a;
                float f = iArr[1] - os5Var.b;
                this.W = f;
                if (!this.a0) {
                    this.a0 = true;
                    this.Y = f;
                    if (this.T != null) {
                        float height = f + this.L.getHeight() + this.T.getHeight();
                        int height2 = fxbVar.getHeight();
                        os5 os5Var2 = this.n;
                        if (height > ((height2 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) {
                            int height3 = fxbVar.getHeight();
                            os5 os5Var3 = this.n;
                            this.Y = ((((height3 - os5Var3.b) - os5Var3.d) - hl.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                        }
                    }
                    int e2 = this.J.e2(this.P);
                    this.J.X1(e2);
                    float W1 = this.J.W1(e2);
                    float f2 = this.W;
                    this.Z = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = fxbVar.getHeight();
                    os5 os5Var4 = this.n;
                    int M = ((height4 - os5Var4.b) - os5Var4.d) - hl.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = fxbVar.getHeight();
                        os5 os5Var5 = this.n;
                        this.Z = ((((height5 - os5Var5.b) - os5Var5.d) - hl.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.R != null) {
                        float height6 = this.Z + f3 + r3.getHeight();
                        int height7 = fxbVar.getHeight();
                        os5 os5Var6 = this.n;
                        if (height6 > (((height7 - os5Var6.b) - os5Var6.d) - hl.M(78.0f)) - textView.getHeight()) {
                            int height8 = fxbVar.getHeight();
                            os5 os5Var7 = this.n;
                            this.Z = (((((height8 - os5Var7.b) - os5Var7.d) - hl.M(78.0f)) - textView.getHeight()) - r1) - this.R.getHeight();
                        }
                    }
                }
                e();
            } else {
                this.W = 0.0f;
                this.V = 0.0f;
            }
            this.X = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        b(true);
    }

    public final void e() {
        kr1 kr1Var = this.e;
        float positionAnimated = kr1Var.getPositionAnimated();
        float V1 = hl.V1(positionAnimated, 0, -kr1Var.getWidth());
        float V12 = hl.V1(positionAnimated, kr1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.W;
                this.Y = f;
                float height = f + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                fxb fxbVar = this.b;
                int height2 = fxbVar.getHeight();
                os5 os5Var = this.n;
                if (height > ((height2 - os5Var.b) - os5Var.d) - hl.M(66.0f)) {
                    int height3 = fxbVar.getHeight();
                    os5 os5Var2 = this.n;
                    this.Y = ((((height3 - os5Var2.b) - os5Var2.d) - hl.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.K.setTranslationX(hl.S1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + V12);
        this.K.setTranslationY(hl.S1(this.W, this.Y, this.c0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.T;
        fxb fxbVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            tl8 tl8Var = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((V12 + 0.0f) + tl8Var.getLeft())) - hl.M(8.0f)) - this.T.getLeft());
            } else {
                viewGroup2.setTranslationX((((V12 + 0.0f) + (tl8Var.b3() ? hl.M(48.0f) : 0)) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = fxbVar2.getMeasuredWidth() - (this.T.getX() - V12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - fxbVar2.getTop());
            this.T.setAlpha(this.y);
            float S1 = hl.S1(0.75f, 1.0f, this.y);
            this.T.setScaleX(S1);
            this.T.setScaleY(S1);
        }
        this.J.setTranslationX(hl.S1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + V1);
        this.J.setTranslationY(hl.S1(this.W, this.Z, this.c0 ? 1.0f : this.y));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            gxb gxbVar = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((V1 + 0.0f) + gxbVar.getLeft())) - hl.M(8.0f)) - this.R.getLeft());
            } else {
                viewGroup3.setTranslationX((((V1 + 0.0f) + (gxbVar.b3() ? hl.M(48.0f) : 0)) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = fxbVar2.getMeasuredWidth() - (this.R.getX() - V12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - fxbVar2.getTop());
            this.R.setAlpha(this.y);
            float S12 = hl.S1(0.75f, 1.0f, this.y);
            this.R.setScaleX(S12);
            this.R.setScaleY(S12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = V12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + hl.M(22.0f)) - fxbVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(V1);
        textView.setAlpha(this.y);
        z77 z77Var = this.h;
        z77Var.setSelectedTab(positionAnimated);
        z77Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fxb fxbVar = this.b;
        setContentView(fxbVar, layoutParams);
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
        fxbVar.setSystemUiVisibility(1284);
        hl.k3(fxbVar, !xrb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (hl.L1(getContext())) {
            super.show();
            dy9.d(new b8b(this, (byte) 8));
            this.O = true;
            a(true, null);
        }
    }
}
