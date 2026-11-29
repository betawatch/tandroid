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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lwb extends Dialog {
    public float E;
    public final g15 F;
    public final lm0 G;
    public s67 H;
    public boolean I;
    public jwb J;
    public uk8 K;
    public bd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public x69 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final wqb a;
    public boolean a0;
    public final iwb b;
    public boolean b0;
    public final iwb c;
    public boolean c0;
    public final iwb d;
    public su1 d0;
    public final is1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final r77 h;
    public gs5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public lwb(Activity activity, wqb wqbVar) {
        super(activity, R.style.TransparentDialog);
        this.n = gs5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = wqbVar;
        iwb iwbVar = new iwb(this, activity, (byte) 0);
        this.b = iwbVar;
        byte b = 21;
        iwbVar.setOnClickListener(new ama(this, b));
        g15 g15Var = new g15();
        this.F = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.G = lm0Var;
        lm0Var.h = new amc(iwbVar);
        lm0Var.i = iwbVar;
        iwb iwbVar2 = new iwb(this, activity, (byte) 1);
        this.c = iwbVar2;
        iwbVar2.setClipToPadding(false);
        iwbVar.addView(iwbVar2, dve.e(-1, -1, op7.D1));
        is1 is1Var = new is1((byte) 9, activity, this);
        this.e = is1Var;
        is1Var.setAdapter(new bo0((byte) 8, activity, this));
        iwbVar2.addView(is1Var, dve.e(-1, -1, op7.D1));
        iwb iwbVar3 = new iwb(this, activity, (byte) 2);
        this.d = iwbVar3;
        iwbVar2.addView(iwbVar3, dve.e(-1, -1, op7.D1));
        r77 r77Var = new r77(activity, wqbVar);
        this.h = r77Var;
        r77Var.a(0, nd6.M0(2131743690, null));
        r77Var.a(1, nd6.M0(2131743691, null));
        iwbVar2.addView(r77Var, dve.e(-1, 66, 80));
        r77Var.setOnTabClick(new kk9(is1Var, b));
        jm0 c = lm0Var.c(r77Var, null, false);
        c.q(swd.k(wqbVar));
        c.S.e = true;
        c.r(hm.L(8.0f));
        c.s(hm.L(16.0f));
        r77Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(r77Var.getColor());
        textView.setText(nd6.M0(2131743692, null));
        textView.setGravity(17);
        iwbVar2.addView(textView, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        dr8 dr8Var = new dr8(this, (byte) 24);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(iwbVar, dr8Var);
    }

    public final void a(boolean z, z58 z58Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gwb
            public final /* synthetic */ lwb b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                lwb lwbVar = this.b;
                switch (b3) {
                    case 0:
                        lwbVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        lwbVar.b.invalidate();
                        lwbVar.c.invalidate();
                        lwbVar.e();
                        break;
                    default:
                        lwbVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.e0.addListener(new qx((Object) this, z, (Object) z58Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.e0;
        r53 r53Var = r53.h;
        valueAnimator3.setInterpolator(r53Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gwb
            public final /* synthetic */ lwb b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                lwb lwbVar = this.b;
                switch (b3) {
                    case 0:
                        lwbVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        lwbVar.b.invalidate();
                        lwbVar.c.invalidate();
                        lwbVar.e();
                        break;
                    default:
                        lwbVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.f0.addListener(new b4a((byte) 8, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(r53Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        bd2 bd2Var;
        x69 x69Var;
        if (z && (x69Var = this.Q) != null && x69Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
            return;
        }
        if (this.b0) {
            return;
        }
        this.b0 = true;
        this.X = false;
        is1 is1Var = this.e;
        is1Var.j();
        boolean z2 = is1Var.getCurrentPosition() == 1;
        if (!z) {
            bd2 bd2Var2 = this.L;
            if (bd2Var2 != null) {
                bd2Var2.setVisibility(0);
                bd2 bd2Var3 = this.L;
                bd2Var3.c6 = -1;
                bd2Var3.invalidate();
            }
        } else if (z2 && (bd2Var = this.L) != null) {
            bd2Var.setVisibility(4);
            this.L.invalidate();
        }
        this.c0 = !z;
        d();
        a(false, new z58((byte) 22, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.X) {
            return;
        }
        iwb iwbVar = this.b;
        if (iwbVar.getWidth() > 0) {
            bd2 bd2Var = this.L;
            if (bd2Var != null) {
                int[] iArr = new int[2];
                bd2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                gs5 gs5Var = this.n;
                this.V = i - gs5Var.a;
                float f = iArr[1] - gs5Var.b;
                this.W = f;
                if (!this.a0) {
                    this.a0 = true;
                    this.Y = f;
                    if (this.T != null) {
                        float height = f + this.L.getHeight() + this.T.getHeight();
                        int height2 = iwbVar.getHeight();
                        gs5 gs5Var2 = this.n;
                        if (height > ((height2 - gs5Var2.b) - gs5Var2.d) - hm.L(66.0f)) {
                            int height3 = iwbVar.getHeight();
                            gs5 gs5Var3 = this.n;
                            this.Y = ((((height3 - gs5Var3.b) - gs5Var3.d) - hm.L(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                        }
                    }
                    int e2 = this.J.e2(this.P);
                    this.J.X1(e2);
                    float W1 = this.J.W1(e2);
                    float f2 = this.W;
                    this.Z = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = iwbVar.getHeight();
                    gs5 gs5Var4 = this.n;
                    int L = ((height4 - gs5Var4.b) - gs5Var4.d) - hm.L(78.0f);
                    TextView textView = this.f;
                    if (f4 > L - textView.getHeight()) {
                        int height5 = iwbVar.getHeight();
                        gs5 gs5Var5 = this.n;
                        this.Z = ((((height5 - gs5Var5.b) - gs5Var5.d) - hm.L(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.R != null) {
                        float height6 = this.Z + f3 + r3.getHeight();
                        int height7 = iwbVar.getHeight();
                        gs5 gs5Var6 = this.n;
                        if (height6 > (((height7 - gs5Var6.b) - gs5Var6.d) - hm.L(78.0f)) - textView.getHeight()) {
                            int height8 = iwbVar.getHeight();
                            gs5 gs5Var7 = this.n;
                            this.Z = (((((height8 - gs5Var7.b) - gs5Var7.d) - hm.L(78.0f)) - textView.getHeight()) - r1) - this.R.getHeight();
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
        is1 is1Var = this.e;
        float positionAnimated = is1Var.getPositionAnimated();
        float U1 = hm.U1(positionAnimated, 0, -is1Var.getWidth());
        float U12 = hm.U1(positionAnimated, is1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.W;
                this.Y = f;
                float height = f + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                iwb iwbVar = this.b;
                int height2 = iwbVar.getHeight();
                gs5 gs5Var = this.n;
                if (height > ((height2 - gs5Var.b) - gs5Var.d) - hm.L(66.0f)) {
                    int height3 = iwbVar.getHeight();
                    gs5 gs5Var2 = this.n;
                    this.Y = ((((height3 - gs5Var2.b) - gs5Var2.d) - hm.L(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.K.setTranslationX(hm.R1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + U12);
        this.K.setTranslationY(hm.R1(this.W, this.Y, this.c0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.T;
        iwb iwbVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            uk8 uk8Var = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((U12 + 0.0f) + uk8Var.getLeft())) - hm.L(8.0f)) - this.T.getLeft());
            } else {
                viewGroup2.setTranslationX((((U12 + 0.0f) + (uk8Var.b3() ? hm.L(48.0f) : 0)) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = iwbVar2.getMeasuredWidth() - (this.T.getX() - U12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - iwbVar2.getTop());
            this.T.setAlpha(this.y);
            float R1 = hm.R1(0.75f, 1.0f, this.y);
            this.T.setScaleX(R1);
            this.T.setScaleY(R1);
        }
        this.J.setTranslationX(hm.R1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + U1);
        this.J.setTranslationY(hm.R1(this.W, this.Z, this.c0 ? 1.0f : this.y));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W1 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            jwb jwbVar = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((U1 + 0.0f) + jwbVar.getLeft())) - hm.L(8.0f)) - this.R.getLeft());
            } else {
                viewGroup3.setTranslationX((((U1 + 0.0f) + (jwbVar.b3() ? hm.L(48.0f) : 0)) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = iwbVar2.getMeasuredWidth() - (this.R.getX() - U12);
            this.R.setTranslationY(((this.J.getY() + ((int) W1)) - this.R.getTop()) - iwbVar2.getTop());
            this.R.setAlpha(this.y);
            float R12 = hm.R1(0.75f, 1.0f, this.y);
            this.R.setScaleX(R12);
            this.R.setScaleY(R12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = U12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + hm.L(22.0f)) - iwbVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(U1);
        textView.setAlpha(this.y);
        r77 r77Var = this.h;
        r77Var.setSelectedTab(positionAnimated);
        r77Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        iwb iwbVar = this.b;
        setContentView(iwbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = op7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        hm.m(attributes);
        window.setAttributes(attributes);
        iwbVar.setSystemUiVisibility(1284);
        hm.j3(iwbVar, !brb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (hm.K1(getContext())) {
            super.show();
            ex9.d(new jbb(this, (byte) 7));
            this.O = true;
            a(true, null);
        }
    }
}
