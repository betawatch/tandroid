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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p0f extends Dialog {
    public float H;
    public final j25 I;
    public final bn0 J;
    public n57 K;
    public boolean L;
    public o0f M;
    public sk8 N;
    public nb2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public o59 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final ave a;
    public boolean a0;
    public final n0f b;
    public float b0;
    public final n0f c;
    public float c0;
    public final n0f d;
    public boolean d0;
    public final lr1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public nt1 g0;
    public final i67 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public wr5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public p0f(Activity activity, ave aveVar) {
        super(activity, R.style.TransparentDialog);
        this.n = wr5.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = aveVar;
        n0f n0fVar = new n0f(this, activity, (byte) 0);
        this.b = n0fVar;
        n0fVar.setOnClickListener(new baa(this, (byte) 27));
        j25 j25Var = new j25();
        this.I = j25Var;
        bn0 bn0Var = new bn0(j25Var, j25Var, j25Var);
        this.J = bn0Var;
        bn0Var.h = new vrf(n0fVar);
        bn0Var.i = n0fVar;
        n0f n0fVar2 = new n0f(this, activity, (byte) 1);
        this.c = n0fVar2;
        n0fVar2.setClipToPadding(false);
        n0fVar.addView(n0fVar2, f2i.e(-1, -1, jq7.D1));
        lr1 lr1Var = new lr1((byte) 11, activity, this);
        this.e = lr1Var;
        lr1Var.setAdapter(new qo0((byte) 9, activity, this));
        n0fVar2.addView(lr1Var, f2i.e(-1, -1, jq7.D1));
        n0f n0fVar3 = new n0f(this, activity, (byte) 2);
        this.d = n0fVar3;
        n0fVar2.addView(n0fVar3, f2i.e(-1, -1, jq7.D1));
        i67 i67Var = new i67(activity, aveVar);
        this.h = i67Var;
        i67Var.a(0, md6.M0(2131743418, null));
        i67Var.a(1, md6.M0(2131743419, null));
        n0fVar2.addView(i67Var, f2i.e(-1, 66, 80));
        i67Var.setOnTabClick(new tg9(lr1Var, (byte) 25));
        zm0 c = bn0Var.c(i67Var, null, false);
        c.q(n3h.k(aveVar));
        c.V.e = true;
        c.r(pm.M(8.0f));
        c.s(pm.M(16.0f));
        i67Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(i67Var.getColor());
        textView.setText(md6.M0(2131743420, null));
        textView.setGravity(17);
        n0fVar2.addView(textView, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        cla claVar = new cla(this, (byte) 8);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(n0fVar, claVar);
    }

    public final void a(boolean z, hu7 hu7Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l0f
            public final /* synthetic */ p0f b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                p0f p0fVar = this.b;
                switch (b3) {
                    case 0:
                        p0fVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        p0fVar.b.invalidate();
                        p0fVar.c.invalidate();
                        p0fVar.e();
                        break;
                    default:
                        p0fVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new ux((Object) this, z, (Object) hu7Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.h0;
        q33 q33Var = q33.h;
        valueAnimator3.setInterpolator(q33Var);
        this.h0.setDuration(j);
        this.h0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l0f
            public final /* synthetic */ p0f b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                p0f p0fVar = this.b;
                switch (b3) {
                    case 0:
                        p0fVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        p0fVar.b.invalidate();
                        p0fVar.c.invalidate();
                        p0fVar.e();
                        break;
                    default:
                        p0fVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.i0.addListener(new qfa(this, z, (byte) 6));
        this.i0.setDuration((long) (j * 1.5f));
        this.i0.setInterpolator(q33Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        nb2 nb2Var;
        o59 o59Var;
        if (z && (o59Var = this.T) != null && o59Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
            return;
        }
        if (this.e0) {
            return;
        }
        this.e0 = true;
        this.a0 = false;
        lr1 lr1Var = this.e;
        lr1Var.j();
        boolean z2 = lr1Var.getCurrentPosition() == 1;
        if (!z) {
            nb2 nb2Var2 = this.O;
            if (nb2Var2 != null) {
                nb2Var2.setVisibility(0);
                nb2 nb2Var3 = this.O;
                nb2Var3.i6 = -1;
                nb2Var3.invalidate();
            }
        } else if (z2 && (nb2Var = this.O) != null) {
            nb2Var.setVisibility(4);
            this.O.invalidate();
        }
        this.f0 = !z;
        d();
        a(false, new hu7((Object) this, z2, (byte) 20));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.a0) {
            return;
        }
        n0f n0fVar = this.b;
        if (n0fVar.getWidth() > 0) {
            nb2 nb2Var = this.O;
            if (nb2Var != null) {
                int[] iArr = new int[2];
                nb2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                wr5 wr5Var = this.n;
                this.Y = i - wr5Var.a;
                float f = iArr[1] - wr5Var.b;
                this.Z = f;
                if (!this.d0) {
                    this.d0 = true;
                    this.b0 = f;
                    if (this.W != null) {
                        float height = f + this.O.getHeight() + this.W.getHeight();
                        int height2 = n0fVar.getHeight();
                        wr5 wr5Var2 = this.n;
                        if (height > ((height2 - wr5Var2.b) - wr5Var2.d) - pm.M(66.0f)) {
                            int height3 = n0fVar.getHeight();
                            wr5 wr5Var3 = this.n;
                            this.b0 = ((((height3 - wr5Var3.b) - wr5Var3.d) - pm.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                        }
                    }
                    int l2 = this.M.l2(this.S);
                    this.M.d2(l2);
                    float c2 = this.M.c2(l2);
                    float f2 = this.Z;
                    this.c0 = f2;
                    float f3 = (int) c2;
                    float f4 = f2 + f3;
                    int height4 = n0fVar.getHeight();
                    wr5 wr5Var4 = this.n;
                    int M = ((height4 - wr5Var4.b) - wr5Var4.d) - pm.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = n0fVar.getHeight();
                        wr5 wr5Var5 = this.n;
                        this.c0 = ((((height5 - wr5Var5.b) - wr5Var5.d) - pm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.U != null) {
                        float height6 = this.c0 + f3 + r3.getHeight();
                        int height7 = n0fVar.getHeight();
                        wr5 wr5Var6 = this.n;
                        if (height6 > (((height7 - wr5Var6.b) - wr5Var6.d) - pm.M(78.0f)) - textView.getHeight()) {
                            int height8 = n0fVar.getHeight();
                            wr5 wr5Var7 = this.n;
                            this.c0 = (((((height8 - wr5Var7.b) - wr5Var7.d) - pm.M(78.0f)) - textView.getHeight()) - r1) - this.U.getHeight();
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
        lr1 lr1Var = this.e;
        float positionAnimated = lr1Var.getPositionAnimated();
        float Y1 = pm.Y1(positionAnimated, 0, -lr1Var.getWidth());
        float Y12 = pm.Y1(positionAnimated, lr1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Z;
                this.b0 = f;
                float height = f + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                n0f n0fVar = this.b;
                int height2 = n0fVar.getHeight();
                wr5 wr5Var = this.n;
                if (height > ((height2 - wr5Var.b) - wr5Var.d) - pm.M(66.0f)) {
                    int height3 = n0fVar.getHeight();
                    wr5 wr5Var2 = this.n;
                    this.b0 = ((((height3 - wr5Var2.b) - wr5Var2.d) - pm.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.N.setTranslationX(pm.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y12);
        this.N.setTranslationY(pm.V1(this.Z, this.b0, this.f0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.W;
        n0f n0fVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            sk8 sk8Var = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + sk8Var.getLeft())) - pm.M(8.0f)) - this.W.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (sk8Var.q3() ? pm.M(48.0f) : 0)) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = n0fVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - n0fVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = pm.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        this.M.setTranslationX(pm.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y1);
        this.M.setTranslationY(pm.V1(this.Z, this.c0, this.f0 ? 1.0f : this.y));
        if (this.U != null) {
            int l2 = this.M.l2(this.S);
            this.M.d2(l2);
            float c2 = this.M.c2(l2);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            o0f o0fVar = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + o0fVar.getLeft())) - pm.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (o0fVar.q3() ? pm.M(48.0f) : 0)) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = n0fVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) c2)) - this.U.getTop()) - n0fVar2.getTop());
            this.U.setAlpha(this.y);
            float V12 = pm.V1(0.75f, 1.0f, this.y);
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
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + pm.M(22.0f)) - n0fVar2.getTop()));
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
        i67 i67Var = this.h;
        i67Var.setSelectedTab(positionAnimated);
        i67Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        n0f n0fVar = this.b;
        setContentView(n0fVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = jq7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        pm.m(attributes);
        window.setAttributes(attributes);
        n0fVar.setSystemUiVisibility(1284);
        pm.o3(n0fVar, !eve.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
            fu9.d(new kxa(this, (byte) 9));
            this.R = true;
            a(true, null);
        }
    }
}
