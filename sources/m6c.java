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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class m6c extends Dialog {
    public float E;
    public final t55 F;
    public final sm0 G;
    public fc7 H;
    public boolean I;
    public k6c J;
    public vs8 K;
    public yd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public hf9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final k0c a;
    public boolean a0;
    public final j6c b;
    public boolean b0;
    public final j6c c;
    public boolean c0;
    public final j6c d;
    public su1 d0;
    public final ks1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final fd7 h;
    public hx5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public m6c(Activity activity, k0c k0cVar) {
        super(activity, R.style.TransparentDialog);
        this.n = hx5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = k0cVar;
        j6c j6cVar = new j6c(this, activity, (byte) 0);
        this.b = j6cVar;
        j6cVar.setOnClickListener(new wsa(this, (byte) 24));
        t55 t55Var = new t55();
        this.F = t55Var;
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.G = sm0Var;
        sm0Var.h = new rwc(j6cVar);
        sm0Var.i = j6cVar;
        j6c j6cVar2 = new j6c(this, activity, (byte) 1);
        this.c = j6cVar2;
        j6cVar2.setClipToPadding(false);
        j6cVar.addView(j6cVar2, o6f.e(-1, -1, xw7.D1));
        ks1 ks1Var = new ks1((byte) 9, activity, this);
        this.e = ks1Var;
        ks1Var.setAdapter(new io0((byte) 8, activity, this));
        j6cVar2.addView(ks1Var, o6f.e(-1, -1, xw7.D1));
        j6c j6cVar3 = new j6c(this, activity, (byte) 2);
        this.d = j6cVar3;
        j6cVar2.addView(j6cVar3, o6f.e(-1, -1, xw7.D1));
        fd7 fd7Var = new fd7(activity, k0cVar);
        this.h = fd7Var;
        fd7Var.a(0, wi6.M0(2131743544, null));
        fd7Var.a(1, wi6.M0(2131743545, null));
        j6cVar2.addView(fd7Var, o6f.e(-1, 66, 80));
        fd7Var.setOnTabClick(new gr9(ks1Var, (byte) 26));
        qm0 c = sm0Var.c(fd7Var, null, false);
        c.q(v7e.k(k0cVar));
        c.S.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        fd7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(fd7Var.getColor());
        textView.setText(wi6.M0(2131743546, null));
        textView.setGravity(17);
        j6cVar2.addView(textView, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        oq9 oq9Var = new oq9((Object) this, (byte) 12);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(j6cVar, oq9Var);
    }

    public final void a(boolean z, n68 n68Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g6c
            public final /* synthetic */ m6c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                m6c m6cVar = this.b;
                switch (b3) {
                    case 0:
                        m6cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        m6cVar.b.invalidate();
                        m6cVar.c.invalidate();
                        m6cVar.e();
                        break;
                    default:
                        m6cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.e0.addListener(new nx((Object) this, z, (Object) n68Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.e0;
        a73 a73Var = a73.h;
        valueAnimator3.setInterpolator(a73Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g6c
            public final /* synthetic */ m6c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                m6c m6cVar = this.b;
                switch (b3) {
                    case 0:
                        m6cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        m6cVar.b.invalidate();
                        m6cVar.c.invalidate();
                        m6cVar.e();
                        break;
                    default:
                        m6cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.f0.addListener(new uma((byte) 7, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(a73Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        yd2 yd2Var;
        hf9 hf9Var;
        if (z && (hf9Var = this.Q) != null && hf9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
            return;
        }
        if (this.b0) {
            return;
        }
        this.b0 = true;
        this.X = false;
        ks1 ks1Var = this.e;
        ks1Var.k();
        boolean z2 = ks1Var.getCurrentPosition() == 1;
        if (!z) {
            yd2 yd2Var2 = this.L;
            if (yd2Var2 != null) {
                yd2Var2.setVisibility(0);
                yd2 yd2Var3 = this.L;
                yd2Var3.f6 = -1;
                yd2Var3.invalidate();
            }
        } else if (z2 && (yd2Var = this.L) != null) {
            yd2Var.setVisibility(4);
            this.L.invalidate();
        }
        this.c0 = !z;
        d();
        a(false, new n68((byte) 20, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.X) {
            return;
        }
        j6c j6cVar = this.b;
        if (j6cVar.getWidth() > 0) {
            yd2 yd2Var = this.L;
            if (yd2Var != null) {
                int[] iArr = new int[2];
                yd2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                hx5 hx5Var = this.n;
                this.V = i - hx5Var.a;
                float f = iArr[1] - hx5Var.b;
                this.W = f;
                if (!this.a0) {
                    this.a0 = true;
                    this.Y = f;
                    if (this.T != null) {
                        float height = f + this.L.getHeight() + this.T.getHeight();
                        int height2 = j6cVar.getHeight();
                        hx5 hx5Var2 = this.n;
                        if (height > ((height2 - hx5Var2.b) - hx5Var2.d) - bm.M(66.0f)) {
                            int height3 = j6cVar.getHeight();
                            hx5 hx5Var3 = this.n;
                            this.Y = ((((height3 - hx5Var3.b) - hx5Var3.d) - bm.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                        }
                    }
                    int i2 = this.J.i2(this.P);
                    this.J.a2(i2);
                    float Z1 = this.J.Z1(i2);
                    float f2 = this.W;
                    this.Z = f2;
                    float f3 = (int) Z1;
                    float f4 = f2 + f3;
                    int height4 = j6cVar.getHeight();
                    hx5 hx5Var4 = this.n;
                    int M = ((height4 - hx5Var4.b) - hx5Var4.d) - bm.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = j6cVar.getHeight();
                        hx5 hx5Var5 = this.n;
                        this.Z = ((((height5 - hx5Var5.b) - hx5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.R != null) {
                        float height6 = this.Z + f3 + r3.getHeight();
                        int height7 = j6cVar.getHeight();
                        hx5 hx5Var6 = this.n;
                        if (height6 > (((height7 - hx5Var6.b) - hx5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                            int height8 = j6cVar.getHeight();
                            hx5 hx5Var7 = this.n;
                            this.Z = (((((height8 - hx5Var7.b) - hx5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - r1) - this.R.getHeight();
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
        ks1 ks1Var = this.e;
        float positionAnimated = ks1Var.getPositionAnimated();
        float Y1 = bm.Y1(positionAnimated, 0, -ks1Var.getWidth());
        float Y12 = bm.Y1(positionAnimated, ks1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.W;
                this.Y = f;
                float height = f + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                j6c j6cVar = this.b;
                int height2 = j6cVar.getHeight();
                hx5 hx5Var = this.n;
                if (height > ((height2 - hx5Var.b) - hx5Var.d) - bm.M(66.0f)) {
                    int height3 = j6cVar.getHeight();
                    hx5 hx5Var2 = this.n;
                    this.Y = ((((height3 - hx5Var2.b) - hx5Var2.d) - bm.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.K.setTranslationX(bm.V1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + Y12);
        this.K.setTranslationY(bm.V1(this.W, this.Y, this.c0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.T;
        j6c j6cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            vs8 vs8Var = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((Y12 + 0.0f) + vs8Var.getLeft())) - bm.M(8.0f)) - this.T.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (vs8Var.m3() ? bm.M(48.0f) : 0)) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = j6cVar2.getMeasuredWidth() - (this.T.getX() - Y12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - j6cVar2.getTop());
            this.T.setAlpha(this.y);
            float V1 = bm.V1(0.75f, 1.0f, this.y);
            this.T.setScaleX(V1);
            this.T.setScaleY(V1);
        }
        this.J.setTranslationX(bm.V1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + Y1);
        this.J.setTranslationY(bm.V1(this.W, this.Z, this.c0 ? 1.0f : this.y));
        if (this.R != null) {
            int i2 = this.J.i2(this.P);
            this.J.a2(i2);
            float Z1 = this.J.Z1(i2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            k6c k6cVar = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((Y1 + 0.0f) + k6cVar.getLeft())) - bm.M(8.0f)) - this.R.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (k6cVar.m3() ? bm.M(48.0f) : 0)) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = j6cVar2.getMeasuredWidth() - (this.R.getX() - Y12);
            this.R.setTranslationY(((this.J.getY() + ((int) Z1)) - this.R.getTop()) - j6cVar2.getTop());
            this.R.setAlpha(this.y);
            float V12 = bm.V1(0.75f, 1.0f, this.y);
            this.R.setScaleX(V12);
            this.R.setScaleY(V12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = Y12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + bm.M(22.0f)) - j6cVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(Y1);
        textView.setAlpha(this.y);
        fd7 fd7Var = this.h;
        fd7Var.setSelectedTab(positionAnimated);
        fd7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        j6c j6cVar = this.b;
        setContentView(j6cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = xw7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        j6cVar.setSystemUiVisibility(1284);
        bm.n3(j6cVar, !p0c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.O1(getContext())) {
            super.show();
            g5a.d(new bbb(this, (byte) 9));
            this.O = true;
            a(true, null);
        }
    }
}
