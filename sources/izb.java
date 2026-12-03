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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class izb extends Dialog {
    public float E;
    public final y25 F;
    public final jm0 G;
    public u87 H;
    public boolean I;
    public gzb J;
    public on8 K;
    public md2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public s99 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final stb a;
    public boolean a0;
    public final fzb b;
    public boolean b0;
    public final fzb c;
    public boolean c0;
    public final fzb d;
    public vu1 d0;
    public final js1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final u97 h;
    public gu5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public izb(Activity activity, stb stbVar) {
        super(activity, R.style.TransparentDialog);
        this.n = gu5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = stbVar;
        fzb fzbVar = new fzb(this, activity, (byte) 0);
        this.b = fzbVar;
        fzbVar.setOnClickListener(new gya(this, (byte) 18));
        y25 y25Var = new y25();
        this.F = y25Var;
        jm0 jm0Var = new jm0(y25Var, y25Var, y25Var);
        this.G = jm0Var;
        jm0Var.h = new zoc(fzbVar);
        jm0Var.i = fzbVar;
        fzb fzbVar2 = new fzb(this, activity, (byte) 1);
        this.c = fzbVar2;
        fzbVar2.setClipToPadding(false);
        fzbVar.addView(fzbVar2, sye.e(-1, -1, es7.D1));
        js1 js1Var = new js1((byte) 9, activity, this);
        this.e = js1Var;
        js1Var.setAdapter(new zn0((byte) 8, activity, this));
        fzbVar2.addView(js1Var, sye.e(-1, -1, es7.D1));
        fzb fzbVar3 = new fzb(this, activity, (byte) 2);
        this.d = fzbVar3;
        fzbVar2.addView(fzbVar3, sye.e(-1, -1, es7.D1));
        u97 u97Var = new u97(activity, stbVar);
        this.h = u97Var;
        u97Var.a(0, qf6.M0(2131743706, null));
        u97Var.a(1, qf6.M0(2131743707, null));
        fzbVar2.addView(u97Var, sye.e(-1, 66, 80));
        u97Var.setOnTabClick(new bn9(js1Var, (byte) 21));
        hm0 c = jm0Var.c(u97Var, null, false);
        c.q(h0e.k(stbVar));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        u97Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(u97Var.getColor());
        textView.setText(qf6.M0(2131743708, null));
        textView.setGravity(17);
        fzbVar2.addView(textView, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        yt8 yt8Var = new yt8(this, (byte) 24);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(fzbVar, yt8Var);
    }

    public final void a(boolean z, r88 r88Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: czb
            public final /* synthetic */ izb b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                izb izbVar = this.b;
                switch (b3) {
                    case 0:
                        izbVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        izbVar.b.invalidate();
                        izbVar.c.invalidate();
                        izbVar.e();
                        break;
                    default:
                        izbVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.e0.addListener(new dx((Object) this, z, (Object) r88Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.e0;
        k63 k63Var = k63.h;
        valueAnimator3.setInterpolator(k63Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: czb
            public final /* synthetic */ izb b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                izb izbVar = this.b;
                switch (b3) {
                    case 0:
                        izbVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        izbVar.b.invalidate();
                        izbVar.c.invalidate();
                        izbVar.e();
                        break;
                    default:
                        izbVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.f0.addListener(new t6a((byte) 8, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(k63Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        md2 md2Var;
        s99 s99Var;
        if (z && (s99Var = this.Q) != null && s99Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
            return;
        }
        if (this.b0) {
            return;
        }
        this.b0 = true;
        this.X = false;
        js1 js1Var = this.e;
        js1Var.h();
        boolean z2 = js1Var.getCurrentPosition() == 1;
        if (!z) {
            md2 md2Var2 = this.L;
            if (md2Var2 != null) {
                md2Var2.setVisibility(0);
                md2 md2Var3 = this.L;
                md2Var3.f6 = -1;
                md2Var3.invalidate();
            }
        } else if (z2 && (md2Var = this.L) != null) {
            md2Var.setVisibility(4);
            this.L.invalidate();
        }
        this.c0 = !z;
        d();
        a(false, new r88((byte) 19, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.X) {
            return;
        }
        fzb fzbVar = this.b;
        if (fzbVar.getWidth() > 0) {
            md2 md2Var = this.L;
            if (md2Var != null) {
                int[] iArr = new int[2];
                md2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                gu5 gu5Var = this.n;
                this.V = i - gu5Var.a;
                float f = iArr[1] - gu5Var.b;
                this.W = f;
                if (!this.a0) {
                    this.a0 = true;
                    this.Y = f;
                    if (this.T != null) {
                        float height = f + this.L.getHeight() + this.T.getHeight();
                        int height2 = fzbVar.getHeight();
                        gu5 gu5Var2 = this.n;
                        if (height > ((height2 - gu5Var2.b) - gu5Var2.d) - pl.M(66.0f)) {
                            int height3 = fzbVar.getHeight();
                            gu5 gu5Var3 = this.n;
                            this.Y = ((((height3 - gu5Var3.b) - gu5Var3.d) - pl.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                        }
                    }
                    int e2 = this.J.e2(this.P);
                    this.J.X1(e2);
                    float W1 = this.J.W1(e2);
                    float f2 = this.W;
                    this.Z = f2;
                    float f3 = (int) W1;
                    float f4 = f2 + f3;
                    int height4 = fzbVar.getHeight();
                    gu5 gu5Var4 = this.n;
                    int M = ((height4 - gu5Var4.b) - gu5Var4.d) - pl.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = fzbVar.getHeight();
                        gu5 gu5Var5 = this.n;
                        this.Z = ((((height5 - gu5Var5.b) - gu5Var5.d) - pl.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.R != null) {
                        float height6 = this.Z + f3 + r3.getHeight();
                        int height7 = fzbVar.getHeight();
                        gu5 gu5Var6 = this.n;
                        if (height6 > (((height7 - gu5Var6.b) - gu5Var6.d) - pl.M(78.0f)) - textView.getHeight()) {
                            int height8 = fzbVar.getHeight();
                            gu5 gu5Var7 = this.n;
                            this.Z = (((((height8 - gu5Var7.b) - gu5Var7.d) - pl.M(78.0f)) - textView.getHeight()) - r1) - this.R.getHeight();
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
        js1 js1Var = this.e;
        float positionAnimated = js1Var.getPositionAnimated();
        float W1 = pl.W1(positionAnimated, 0, -js1Var.getWidth());
        float W12 = pl.W1(positionAnimated, js1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.W;
                this.Y = f;
                float height = f + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                fzb fzbVar = this.b;
                int height2 = fzbVar.getHeight();
                gu5 gu5Var = this.n;
                if (height > ((height2 - gu5Var.b) - gu5Var.d) - pl.M(66.0f)) {
                    int height3 = fzbVar.getHeight();
                    gu5 gu5Var2 = this.n;
                    this.Y = ((((height3 - gu5Var2.b) - gu5Var2.d) - pl.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.K.setTranslationX(pl.T1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + W12);
        this.K.setTranslationY(pl.T1(this.W, this.Y, this.c0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.T;
        fzb fzbVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            on8 on8Var = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((W12 + 0.0f) + on8Var.getLeft())) - pl.M(8.0f)) - this.T.getLeft());
            } else {
                viewGroup2.setTranslationX((((W12 + 0.0f) + (on8Var.b3() ? pl.M(48.0f) : 0)) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = fzbVar2.getMeasuredWidth() - (this.T.getX() - W12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - fzbVar2.getTop());
            this.T.setAlpha(this.y);
            float T1 = pl.T1(0.75f, 1.0f, this.y);
            this.T.setScaleX(T1);
            this.T.setScaleY(T1);
        }
        this.J.setTranslationX(pl.T1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + W1);
        this.J.setTranslationY(pl.T1(this.W, this.Z, this.c0 ? 1.0f : this.y));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.X1(e2);
            float W13 = this.J.W1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            gzb gzbVar = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((W1 + 0.0f) + gzbVar.getLeft())) - pl.M(8.0f)) - this.R.getLeft());
            } else {
                viewGroup3.setTranslationX((((W1 + 0.0f) + (gzbVar.b3() ? pl.M(48.0f) : 0)) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = fzbVar2.getMeasuredWidth() - (this.R.getX() - W12);
            this.R.setTranslationY(((this.J.getY() + ((int) W13)) - this.R.getTop()) - fzbVar2.getTop());
            this.R.setAlpha(this.y);
            float T12 = pl.T1(0.75f, 1.0f, this.y);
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + pl.M(22.0f)) - fzbVar2.getTop()));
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
        u97 u97Var = this.h;
        u97Var.setSelectedTab(positionAnimated);
        u97Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fzb fzbVar = this.b;
        setContentView(fzbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = es7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        pl.m(attributes);
        window.setAttributes(attributes);
        fzbVar.setSystemUiVisibility(1284);
        pl.l3(fzbVar, !wtb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            super.show();
            wz9.d(new aab(this, (byte) 8));
            this.O = true;
            a(true, null);
        }
    }
}
