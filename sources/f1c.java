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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f1c extends Dialog {
    public float E;
    public final m35 F;
    public final nm0 G;
    public k97 H;
    public boolean I;
    public d1c J;
    public ep8 K;
    public qd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public ib9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final nvb a;
    public boolean a0;
    public final c1c b;
    public boolean b0;
    public final c1c c;
    public boolean c0;
    public final c1c d;
    public zu1 d0;
    public final os1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final ka7 h;
    public uu5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public f1c(Activity activity, nvb nvbVar) {
        super(activity, R.style.TransparentDialog);
        this.n = uu5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = nvbVar;
        c1c c1cVar = new c1c(this, activity, (byte) 0);
        this.b = c1cVar;
        c1cVar.setOnClickListener(new mya(this, (byte) 19));
        m35 m35Var = new m35();
        this.F = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.G = nm0Var;
        nm0Var.h = new wqc(c1cVar);
        nm0Var.i = c1cVar;
        c1c c1cVar2 = new c1c(this, activity, (byte) 1);
        this.c = c1cVar2;
        c1cVar2.setClipToPadding(false);
        c1cVar.addView(c1cVar2, n0f.e(-1, -1, yt7.D1));
        os1 os1Var = new os1((byte) 9, activity, this);
        this.e = os1Var;
        os1Var.setAdapter(new eo0((byte) 8, activity, this));
        c1cVar2.addView(os1Var, n0f.e(-1, -1, yt7.D1));
        c1c c1cVar3 = new c1c(this, activity, (byte) 2);
        this.d = c1cVar3;
        c1cVar2.addView(c1cVar3, n0f.e(-1, -1, yt7.D1));
        ka7 ka7Var = new ka7(activity, nvbVar);
        this.h = ka7Var;
        ka7Var.a(0, fg6.M0(2131743664, null));
        ka7Var.a(1, fg6.M0(2131743665, null));
        c1cVar2.addView(ka7Var, n0f.e(-1, 66, 80));
        ka7Var.setOnTabClick(new ax9(os1Var, (byte) 20));
        lm0 c = nm0Var.c(ka7Var, null, false);
        c.q(c2e.k(nvbVar));
        c.T.e = true;
        c.r(ul.M(8.0f));
        c.s(ul.M(16.0f));
        ka7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ka7Var.getColor());
        textView.setText(fg6.M0(2131743666, null));
        textView.setGravity(17);
        c1cVar2.addView(textView, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        cp8 cp8Var = new cp8(this, (byte) 24);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(c1cVar, cp8Var);
    }

    public final void a(boolean z, ga8 ga8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: z0c
            public final /* synthetic */ f1c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                f1c f1cVar = this.b;
                switch (b3) {
                    case 0:
                        f1cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        f1cVar.b.invalidate();
                        f1cVar.c.invalidate();
                        f1cVar.e();
                        break;
                    default:
                        f1cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.e0.addListener(new ix((Object) this, z, (Object) ga8Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.e0;
        n63 n63Var = n63.h;
        valueAnimator3.setInterpolator(n63Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: z0c
            public final /* synthetic */ f1c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                f1c f1cVar = this.b;
                switch (b3) {
                    case 0:
                        f1cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        f1cVar.b.invalidate();
                        f1cVar.c.invalidate();
                        f1cVar.e();
                        break;
                    default:
                        f1cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.f0.addListener(new m8a((byte) 8, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(n63Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        qd2 qd2Var;
        ib9 ib9Var;
        if (z && (ib9Var = this.Q) != null && ib9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
            return;
        }
        if (this.b0) {
            return;
        }
        this.b0 = true;
        this.X = false;
        os1 os1Var = this.e;
        os1Var.h();
        boolean z2 = os1Var.getCurrentPosition() == 1;
        if (!z) {
            qd2 qd2Var2 = this.L;
            if (qd2Var2 != null) {
                qd2Var2.setVisibility(0);
                qd2 qd2Var3 = this.L;
                qd2Var3.e6 = -1;
                qd2Var3.invalidate();
            }
        } else if (z2 && (qd2Var = this.L) != null) {
            qd2Var.setVisibility(4);
            this.L.invalidate();
        }
        this.c0 = !z;
        d();
        a(false, new ga8((byte) 19, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.X) {
            return;
        }
        c1c c1cVar = this.b;
        if (c1cVar.getWidth() > 0) {
            qd2 qd2Var = this.L;
            if (qd2Var != null) {
                int[] iArr = new int[2];
                qd2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                uu5 uu5Var = this.n;
                this.V = i - uu5Var.a;
                float f = iArr[1] - uu5Var.b;
                this.W = f;
                if (!this.a0) {
                    this.a0 = true;
                    this.Y = f;
                    if (this.T != null) {
                        float height = f + this.L.getHeight() + this.T.getHeight();
                        int height2 = c1cVar.getHeight();
                        uu5 uu5Var2 = this.n;
                        if (height > ((height2 - uu5Var2.b) - uu5Var2.d) - ul.M(66.0f)) {
                            int height3 = c1cVar.getHeight();
                            uu5 uu5Var3 = this.n;
                            this.Y = ((((height3 - uu5Var3.b) - uu5Var3.d) - ul.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                        }
                    }
                    int d2 = this.J.d2(this.P);
                    this.J.W1(d2);
                    float V1 = this.J.V1(d2);
                    float f2 = this.W;
                    this.Z = f2;
                    float f3 = (int) V1;
                    float f4 = f2 + f3;
                    int height4 = c1cVar.getHeight();
                    uu5 uu5Var4 = this.n;
                    int M = ((height4 - uu5Var4.b) - uu5Var4.d) - ul.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = c1cVar.getHeight();
                        uu5 uu5Var5 = this.n;
                        this.Z = ((((height5 - uu5Var5.b) - uu5Var5.d) - ul.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.R != null) {
                        float height6 = this.Z + f3 + r3.getHeight();
                        int height7 = c1cVar.getHeight();
                        uu5 uu5Var6 = this.n;
                        if (height6 > (((height7 - uu5Var6.b) - uu5Var6.d) - ul.M(78.0f)) - textView.getHeight()) {
                            int height8 = c1cVar.getHeight();
                            uu5 uu5Var7 = this.n;
                            this.Z = (((((height8 - uu5Var7.b) - uu5Var7.d) - ul.M(78.0f)) - textView.getHeight()) - r1) - this.R.getHeight();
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
        os1 os1Var = this.e;
        float positionAnimated = os1Var.getPositionAnimated();
        float W1 = ul.W1(positionAnimated, 0, -os1Var.getWidth());
        float W12 = ul.W1(positionAnimated, os1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.W;
                this.Y = f;
                float height = f + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                c1c c1cVar = this.b;
                int height2 = c1cVar.getHeight();
                uu5 uu5Var = this.n;
                if (height > ((height2 - uu5Var.b) - uu5Var.d) - ul.M(66.0f)) {
                    int height3 = c1cVar.getHeight();
                    uu5 uu5Var2 = this.n;
                    this.Y = ((((height3 - uu5Var2.b) - uu5Var2.d) - ul.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.K.setTranslationX(ul.T1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + W12);
        this.K.setTranslationY(ul.T1(this.W, this.Y, this.c0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.T;
        c1c c1cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            ep8 ep8Var = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((W12 + 0.0f) + ep8Var.getLeft())) - ul.M(8.0f)) - this.T.getLeft());
            } else {
                viewGroup2.setTranslationX((((W12 + 0.0f) + (ep8Var.Z2() ? ul.M(48.0f) : 0)) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = c1cVar2.getMeasuredWidth() - (this.T.getX() - W12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - c1cVar2.getTop());
            this.T.setAlpha(this.y);
            float T1 = ul.T1(0.75f, 1.0f, this.y);
            this.T.setScaleX(T1);
            this.T.setScaleY(T1);
        }
        this.J.setTranslationX(ul.T1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + W1);
        this.J.setTranslationY(ul.T1(this.W, this.Z, this.c0 ? 1.0f : this.y));
        if (this.R != null) {
            int d2 = this.J.d2(this.P);
            this.J.W1(d2);
            float V1 = this.J.V1(d2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            d1c d1cVar = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((W1 + 0.0f) + d1cVar.getLeft())) - ul.M(8.0f)) - this.R.getLeft());
            } else {
                viewGroup3.setTranslationX((((W1 + 0.0f) + (d1cVar.Z2() ? ul.M(48.0f) : 0)) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = c1cVar2.getMeasuredWidth() - (this.R.getX() - W12);
            this.R.setTranslationY(((this.J.getY() + ((int) V1)) - this.R.getTop()) - c1cVar2.getTop());
            this.R.setAlpha(this.y);
            float T12 = ul.T1(0.75f, 1.0f, this.y);
            this.R.setScaleX(T12);
            this.R.setScaleY(T12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = W12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + ul.M(22.0f)) - c1cVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(W1);
        textView.setAlpha(this.y);
        ka7 ka7Var = this.h;
        ka7Var.setSelectedTab(positionAnimated);
        ka7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        c1c c1cVar = this.b;
        setContentView(c1cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = yt7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        ul.m(attributes);
        window.setAttributes(attributes);
        c1cVar.setSystemUiVisibility(1284);
        ul.l3(c1cVar, !svb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ul.M1(getContext())) {
            super.show();
            o1a.d(new x6b(this, (byte) 9));
            this.O = true;
            a(true, null);
        }
    }
}
