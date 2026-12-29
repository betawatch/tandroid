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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pre extends Dialog {
    public float H;
    public final z65 I;
    public final kn0 J;
    public dc7 K;
    public boolean L;
    public ore M;
    public ms8 N;
    public pd2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public ne9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final ule a;
    public boolean a0;
    public final nre b;
    public float b0;
    public final nre c;
    public float c0;
    public final nre d;
    public boolean d0;
    public final os1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public vu1 g0;
    public final ad7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public ex5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public pre(Activity activity, ule uleVar) {
        super(activity, R.style.TransparentDialog);
        this.n = ex5.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = uleVar;
        nre nreVar = new nre(this, activity, (byte) 0);
        this.b = nreVar;
        nreVar.setOnClickListener(new yka(this, (byte) 27));
        z65 z65Var = new z65();
        this.I = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.J = kn0Var;
        kn0Var.h = new tjf(nreVar);
        kn0Var.i = nreVar;
        nre nreVar2 = new nre(this, activity, (byte) 1);
        this.c = nreVar2;
        nreVar2.setClipToPadding(false);
        nreVar.addView(nreVar2, euh.e(-1, -1, ex7.D1));
        os1 os1Var = new os1((byte) 10, activity, this);
        this.e = os1Var;
        os1Var.setAdapter(new ap0((byte) 9, activity, this));
        nreVar2.addView(os1Var, euh.e(-1, -1, ex7.D1));
        nre nreVar3 = new nre(this, activity, (byte) 2);
        this.d = nreVar3;
        nreVar2.addView(nreVar3, euh.e(-1, -1, ex7.D1));
        ad7 ad7Var = new ad7(activity, uleVar);
        this.h = ad7Var;
        ad7Var.a(0, fj6.M0(2131743482, null));
        ad7Var.a(1, fj6.M0(2131743483, null));
        nreVar2.addView(ad7Var, euh.e(-1, 66, 80));
        ad7Var.setOnTabClick(new fq9(os1Var, (byte) 25));
        in0 c = kn0Var.c(ad7Var, null, false);
        c.q(awg.k(uleVar));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ad7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ad7Var.getColor());
        textView.setText(fj6.M0(2131743484, null));
        textView.setGravity(17);
        nreVar2.addView(textView, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        h39 h39Var = new h39(this, (byte) 21);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(nreVar, h39Var);
    }

    public final void a(boolean z, f18 f18Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lre
            public final /* synthetic */ pre b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                pre preVar = this.b;
                switch (b3) {
                    case 0:
                        preVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        preVar.b.invalidate();
                        preVar.c.invalidate();
                        preVar.e();
                        break;
                    default:
                        preVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new yx((Object) this, z, (Object) f18Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.h0;
        i63 i63Var = i63.h;
        valueAnimator3.setInterpolator(i63Var);
        this.h0.setDuration(j);
        this.h0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lre
            public final /* synthetic */ pre b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                pre preVar = this.b;
                switch (b3) {
                    case 0:
                        preVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        preVar.b.invalidate();
                        preVar.c.invalidate();
                        preVar.e();
                        break;
                    default:
                        preVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.i0.addListener(new uqa(this, z, (byte) 6));
        this.i0.setDuration((long) (j * 1.5f));
        this.i0.setInterpolator(i63Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        pd2 pd2Var;
        ne9 ne9Var;
        if (z && (ne9Var = this.T) != null && ne9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
            return;
        }
        if (this.e0) {
            return;
        }
        this.e0 = true;
        this.a0 = false;
        os1 os1Var = this.e;
        os1Var.j();
        boolean z2 = os1Var.getCurrentPosition() == 1;
        if (!z) {
            pd2 pd2Var2 = this.O;
            if (pd2Var2 != null) {
                pd2Var2.setVisibility(0);
                pd2 pd2Var3 = this.O;
                pd2Var3.i6 = -1;
                pd2Var3.invalidate();
            }
        } else if (z2 && (pd2Var = this.O) != null) {
            pd2Var.setVisibility(4);
            this.O.invalidate();
        }
        this.f0 = !z;
        d();
        a(false, new f18((Object) this, z2, (byte) 20));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.a0) {
            return;
        }
        nre nreVar = this.b;
        if (nreVar.getWidth() > 0) {
            pd2 pd2Var = this.O;
            if (pd2Var != null) {
                int[] iArr = new int[2];
                pd2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                ex5 ex5Var = this.n;
                this.Y = i - ex5Var.a;
                float f = iArr[1] - ex5Var.b;
                this.Z = f;
                if (!this.d0) {
                    this.d0 = true;
                    this.b0 = f;
                    if (this.W != null) {
                        float height = f + this.O.getHeight() + this.W.getHeight();
                        int height2 = nreVar.getHeight();
                        ex5 ex5Var2 = this.n;
                        if (height > ((height2 - ex5Var2.b) - ex5Var2.d) - nm.M(66.0f)) {
                            int height3 = nreVar.getHeight();
                            ex5 ex5Var3 = this.n;
                            this.b0 = ((((height3 - ex5Var3.b) - ex5Var3.d) - nm.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                        }
                    }
                    int l2 = this.M.l2(this.S);
                    this.M.d2(l2);
                    float c2 = this.M.c2(l2);
                    float f2 = this.Z;
                    this.c0 = f2;
                    float f3 = (int) c2;
                    float f4 = f2 + f3;
                    int height4 = nreVar.getHeight();
                    ex5 ex5Var4 = this.n;
                    int M = ((height4 - ex5Var4.b) - ex5Var4.d) - nm.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = nreVar.getHeight();
                        ex5 ex5Var5 = this.n;
                        this.c0 = ((((height5 - ex5Var5.b) - ex5Var5.d) - nm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.U != null) {
                        float height6 = this.c0 + f3 + r3.getHeight();
                        int height7 = nreVar.getHeight();
                        ex5 ex5Var6 = this.n;
                        if (height6 > (((height7 - ex5Var6.b) - ex5Var6.d) - nm.M(78.0f)) - textView.getHeight()) {
                            int height8 = nreVar.getHeight();
                            ex5 ex5Var7 = this.n;
                            this.c0 = (((((height8 - ex5Var7.b) - ex5Var7.d) - nm.M(78.0f)) - textView.getHeight()) - r1) - this.U.getHeight();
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
        os1 os1Var = this.e;
        float positionAnimated = os1Var.getPositionAnimated();
        float Y1 = nm.Y1(positionAnimated, 0, -os1Var.getWidth());
        float Y12 = nm.Y1(positionAnimated, os1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Z;
                this.b0 = f;
                float height = f + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                nre nreVar = this.b;
                int height2 = nreVar.getHeight();
                ex5 ex5Var = this.n;
                if (height > ((height2 - ex5Var.b) - ex5Var.d) - nm.M(66.0f)) {
                    int height3 = nreVar.getHeight();
                    ex5 ex5Var2 = this.n;
                    this.b0 = ((((height3 - ex5Var2.b) - ex5Var2.d) - nm.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.N.setTranslationX(nm.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y12);
        this.N.setTranslationY(nm.V1(this.Z, this.b0, this.f0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.W;
        nre nreVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            ms8 ms8Var = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + ms8Var.getLeft())) - nm.M(8.0f)) - this.W.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (ms8Var.q3() ? nm.M(48.0f) : 0)) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = nreVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - nreVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = nm.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        this.M.setTranslationX(nm.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y1);
        this.M.setTranslationY(nm.V1(this.Z, this.c0, this.f0 ? 1.0f : this.y));
        if (this.U != null) {
            int l2 = this.M.l2(this.S);
            this.M.d2(l2);
            float c2 = this.M.c2(l2);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            ore oreVar = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + oreVar.getLeft())) - nm.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (oreVar.q3() ? nm.M(48.0f) : 0)) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = nreVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) c2)) - this.U.getTop()) - nreVar2.getTop());
            this.U.setAlpha(this.y);
            float V12 = nm.V1(0.75f, 1.0f, this.y);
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
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + nm.M(22.0f)) - nreVar2.getTop()));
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
        ad7 ad7Var = this.h;
        ad7Var.setSelectedTab(positionAnimated);
        ad7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        nre nreVar = this.b;
        setContentView(nreVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ex7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        nm.m(attributes);
        window.setAttributes(attributes);
        nreVar.setSystemUiVisibility(1284);
        nm.o3(nreVar, !yle.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (nm.O1(getContext())) {
            super.show();
            l4a.d(new h9b(this, (byte) 9));
            this.R = true;
            a(true, null);
        }
    }
}
