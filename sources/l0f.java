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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l0f extends Dialog {
    public float H;
    public final f45 I;
    public final en0 J;
    public z77 K;
    public boolean L;
    public k0f M;
    public rn8 N;
    public hc2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public c99 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final wue a;
    public boolean a0;
    public final j0f b;
    public float b0;
    public final j0f c;
    public float c0;
    public final j0f d;
    public boolean d0;
    public final tr1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public xt1 g0;
    public final w87 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public ut5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public l0f(Activity activity, wue wueVar) {
        super(activity, R.style.TransparentDialog);
        this.n = ut5.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = wueVar;
        j0f j0fVar = new j0f(this, activity, (byte) 0);
        this.b = j0fVar;
        byte b = 27;
        j0fVar.setOnClickListener(new nea(this, b));
        f45 f45Var = new f45();
        this.I = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.J = en0Var;
        en0Var.h = new xrf(j0fVar);
        en0Var.i = j0fVar;
        j0f j0fVar2 = new j0f(this, activity, (byte) 1);
        this.c = j0fVar2;
        j0fVar2.setClipToPadding(false);
        j0fVar.addView(j0fVar2, g2i.e(-1, -1, ws7.D1));
        tr1 tr1Var = new tr1((byte) 11, activity, this);
        this.e = tr1Var;
        tr1Var.setAdapter(new to0((byte) 9, activity, this));
        j0fVar2.addView(tr1Var, g2i.e(-1, -1, ws7.D1));
        j0f j0fVar3 = new j0f(this, activity, (byte) 2);
        this.d = j0fVar3;
        j0fVar2.addView(j0fVar3, g2i.e(-1, -1, ws7.D1));
        w87 w87Var = new w87(activity, wueVar);
        this.h = w87Var;
        w87Var.a(0, rf6.M0(2131743480, null));
        w87Var.a(1, rf6.M0(2131743481, null));
        j0fVar2.addView(w87Var, g2i.e(-1, 66, 80));
        w87Var.setOnTabClick(new pk9(tr1Var, (byte) 25));
        cn0 c = en0Var.c(w87Var, null, false);
        c.q(u3h.k(wueVar));
        c.V.e = true;
        c.r(pm.M(8.0f));
        c.s(pm.M(16.0f));
        w87Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(w87Var.getColor());
        textView.setText(rf6.M0(2131743482, null));
        textView.setGravity(17);
        j0fVar2.addView(textView, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        je8 je8Var = new je8(this, b);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(j0fVar, je8Var);
    }

    public final void a(boolean z, xw7 xw7Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: h0f
            public final /* synthetic */ l0f b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                l0f l0fVar = this.b;
                switch (b3) {
                    case 0:
                        l0fVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        l0fVar.b.invalidate();
                        l0fVar.c.invalidate();
                        l0fVar.e();
                        break;
                    default:
                        l0fVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new ux((Object) this, z, (Object) xw7Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.h0;
        t43 t43Var = t43.h;
        valueAnimator3.setInterpolator(t43Var);
        this.h0.setDuration(j);
        this.h0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: h0f
            public final /* synthetic */ l0f b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                l0f l0fVar = this.b;
                switch (b3) {
                    case 0:
                        l0fVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        l0fVar.b.invalidate();
                        l0fVar.c.invalidate();
                        l0fVar.e();
                        break;
                    default:
                        l0fVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.i0.addListener(new gka(this, z, (byte) 6));
        this.i0.setDuration((long) (j * 1.5f));
        this.i0.setInterpolator(t43Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        hc2 hc2Var;
        c99 c99Var;
        if (z && (c99Var = this.T) != null && c99Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
            return;
        }
        if (this.e0) {
            return;
        }
        this.e0 = true;
        this.a0 = false;
        tr1 tr1Var = this.e;
        tr1Var.h();
        boolean z2 = tr1Var.getCurrentPosition() == 1;
        if (!z) {
            hc2 hc2Var2 = this.O;
            if (hc2Var2 != null) {
                hc2Var2.setVisibility(0);
                hc2 hc2Var3 = this.O;
                hc2Var3.i6 = -1;
                hc2Var3.invalidate();
            }
        } else if (z2 && (hc2Var = this.O) != null) {
            hc2Var.setVisibility(4);
            this.O.invalidate();
        }
        this.f0 = !z;
        d();
        a(false, new xw7((Object) this, z2, (byte) 20));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.a0) {
            return;
        }
        j0f j0fVar = this.b;
        if (j0fVar.getWidth() > 0) {
            hc2 hc2Var = this.O;
            if (hc2Var != null) {
                int[] iArr = new int[2];
                hc2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                ut5 ut5Var = this.n;
                this.Y = i - ut5Var.a;
                float f = iArr[1] - ut5Var.b;
                this.Z = f;
                if (!this.d0) {
                    this.d0 = true;
                    this.b0 = f;
                    if (this.W != null) {
                        float height = f + this.O.getHeight() + this.W.getHeight();
                        int height2 = j0fVar.getHeight();
                        ut5 ut5Var2 = this.n;
                        if (height > ((height2 - ut5Var2.b) - ut5Var2.d) - pm.M(66.0f)) {
                            int height3 = j0fVar.getHeight();
                            ut5 ut5Var3 = this.n;
                            this.b0 = ((((height3 - ut5Var3.b) - ut5Var3.d) - pm.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                        }
                    }
                    int l2 = this.M.l2(this.S);
                    this.M.d2(l2);
                    float c2 = this.M.c2(l2);
                    float f2 = this.Z;
                    this.c0 = f2;
                    float f3 = (int) c2;
                    float f4 = f2 + f3;
                    int height4 = j0fVar.getHeight();
                    ut5 ut5Var4 = this.n;
                    int M = ((height4 - ut5Var4.b) - ut5Var4.d) - pm.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = j0fVar.getHeight();
                        ut5 ut5Var5 = this.n;
                        this.c0 = ((((height5 - ut5Var5.b) - ut5Var5.d) - pm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.U != null) {
                        float height6 = this.c0 + f3 + r3.getHeight();
                        int height7 = j0fVar.getHeight();
                        ut5 ut5Var6 = this.n;
                        if (height6 > (((height7 - ut5Var6.b) - ut5Var6.d) - pm.M(78.0f)) - textView.getHeight()) {
                            int height8 = j0fVar.getHeight();
                            ut5 ut5Var7 = this.n;
                            this.c0 = (((((height8 - ut5Var7.b) - ut5Var7.d) - pm.M(78.0f)) - textView.getHeight()) - r1) - this.U.getHeight();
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
        tr1 tr1Var = this.e;
        float positionAnimated = tr1Var.getPositionAnimated();
        float Y1 = pm.Y1(positionAnimated, 0, -tr1Var.getWidth());
        float Y12 = pm.Y1(positionAnimated, tr1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Z;
                this.b0 = f;
                float height = f + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                j0f j0fVar = this.b;
                int height2 = j0fVar.getHeight();
                ut5 ut5Var = this.n;
                if (height > ((height2 - ut5Var.b) - ut5Var.d) - pm.M(66.0f)) {
                    int height3 = j0fVar.getHeight();
                    ut5 ut5Var2 = this.n;
                    this.b0 = ((((height3 - ut5Var2.b) - ut5Var2.d) - pm.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.N.setTranslationX(pm.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y12);
        this.N.setTranslationY(pm.V1(this.Z, this.b0, this.f0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.W;
        j0f j0fVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            rn8 rn8Var = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + rn8Var.getLeft())) - pm.M(8.0f)) - this.W.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (rn8Var.q3() ? pm.M(48.0f) : 0)) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = j0fVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - j0fVar2.getTop());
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
            k0f k0fVar = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + k0fVar.getLeft())) - pm.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (k0fVar.q3() ? pm.M(48.0f) : 0)) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = j0fVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) c2)) - this.U.getTop()) - j0fVar2.getTop());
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
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + pm.M(22.0f)) - j0fVar2.getTop()));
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
        w87 w87Var = this.h;
        w87Var.setSelectedTab(positionAnimated);
        w87Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        j0f j0fVar = this.b;
        setContentView(j0fVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ws7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        pm.m(attributes);
        window.setAttributes(attributes);
        j0fVar.setSystemUiVisibility(1284);
        pm.o3(j0fVar, !ave.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
            ny9.d(new j2b(this, (byte) 9));
            this.R = true;
            a(true, null);
        }
    }
}
