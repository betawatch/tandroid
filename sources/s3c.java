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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s3c extends Dialog {
    public float E;
    public final h55 F;
    public final tm0 G;
    public ab7 H;
    public boolean I;
    public q3c J;
    public cr8 K;
    public yd2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public jd9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final yxb a;
    public boolean a0;
    public final p3c b;
    public boolean b0;
    public final p3c c;
    public boolean c0;
    public final p3c d;
    public zu1 d0;
    public final rs1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final ac7 h;
    public uw5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public s3c(Activity activity, yxb yxbVar) {
        super(activity, R.style.TransparentDialog);
        this.n = uw5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = yxbVar;
        p3c p3cVar = new p3c(this, activity, (byte) 0);
        this.b = p3cVar;
        p3cVar.setOnClickListener(new mra(this, (byte) 22));
        h55 h55Var = new h55();
        this.F = h55Var;
        tm0 tm0Var = new tm0(h55Var, h55Var, h55Var);
        this.G = tm0Var;
        tm0Var.h = new gtc(p3cVar);
        tm0Var.i = p3cVar;
        p3c p3cVar2 = new p3c(this, activity, (byte) 1);
        this.c = p3cVar2;
        p3cVar2.setClipToPadding(false);
        p3cVar.addView(p3cVar2, h3f.e(-1, -1, rv7.D1));
        rs1 rs1Var = new rs1((byte) 9, activity, this);
        this.e = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 8, activity, this));
        p3cVar2.addView(rs1Var, h3f.e(-1, -1, rv7.D1));
        p3c p3cVar3 = new p3c(this, activity, (byte) 2);
        this.d = p3cVar3;
        p3cVar2.addView(p3cVar3, h3f.e(-1, -1, rv7.D1));
        ac7 ac7Var = new ac7(activity, yxbVar);
        this.h = ac7Var;
        ac7Var.a(0, hi6.M0(2131743625, null));
        ac7Var.a(1, hi6.M0(2131743626, null));
        p3cVar2.addView(ac7Var, h3f.e(-1, 66, 80));
        ac7Var.setOnTabClick(new hp9(rs1Var, (byte) 23));
        rm0 c = tm0Var.c(ac7Var, null, false);
        c.q(q4e.k(yxbVar));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        ac7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ac7Var.getColor());
        textView.setText(hi6.M0(2131743627, null));
        textView.setGravity(17);
        p3cVar2.addView(textView, h3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        zz8 zz8Var = new zz8(this, (byte) 20);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(p3cVar, zz8Var);
    }

    public final void a(boolean z, hc8 hc8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: n3c
            public final /* synthetic */ s3c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                s3c s3cVar = this.b;
                switch (b3) {
                    case 0:
                        s3cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        s3cVar.b.invalidate();
                        s3cVar.c.invalidate();
                        s3cVar.e();
                        break;
                    default:
                        s3cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.e0.addListener(new nx((Object) this, z, (Object) hc8Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.e0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: n3c
            public final /* synthetic */ s3c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                s3c s3cVar = this.b;
                switch (b3) {
                    case 0:
                        s3cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        s3cVar.b.invalidate();
                        s3cVar.c.invalidate();
                        s3cVar.e();
                        break;
                    default:
                        s3cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.f0.addListener(new haa((byte) 8, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(f73Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        yd2 yd2Var;
        jd9 jd9Var;
        if (z && (jd9Var = this.Q) != null && jd9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
            return;
        }
        if (this.b0) {
            return;
        }
        this.b0 = true;
        this.X = false;
        rs1 rs1Var = this.e;
        rs1Var.j();
        boolean z2 = rs1Var.getCurrentPosition() == 1;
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
        a(false, new hc8((byte) 19, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.X) {
            return;
        }
        p3c p3cVar = this.b;
        if (p3cVar.getWidth() > 0) {
            yd2 yd2Var = this.L;
            if (yd2Var != null) {
                int[] iArr = new int[2];
                yd2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                uw5 uw5Var = this.n;
                this.V = i - uw5Var.a;
                float f = iArr[1] - uw5Var.b;
                this.W = f;
                if (!this.a0) {
                    this.a0 = true;
                    this.Y = f;
                    if (this.T != null) {
                        float height = f + this.L.getHeight() + this.T.getHeight();
                        int height2 = p3cVar.getHeight();
                        uw5 uw5Var2 = this.n;
                        if (height > ((height2 - uw5Var2.b) - uw5Var2.d) - bm.M(66.0f)) {
                            int height3 = p3cVar.getHeight();
                            uw5 uw5Var3 = this.n;
                            this.Y = ((((height3 - uw5Var3.b) - uw5Var3.d) - bm.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                        }
                    }
                    int e2 = this.J.e2(this.P);
                    this.J.W1(e2);
                    float V1 = this.J.V1(e2);
                    float f2 = this.W;
                    this.Z = f2;
                    float f3 = (int) V1;
                    float f4 = f2 + f3;
                    int height4 = p3cVar.getHeight();
                    uw5 uw5Var4 = this.n;
                    int M = ((height4 - uw5Var4.b) - uw5Var4.d) - bm.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = p3cVar.getHeight();
                        uw5 uw5Var5 = this.n;
                        this.Z = ((((height5 - uw5Var5.b) - uw5Var5.d) - bm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.R != null) {
                        float height6 = this.Z + f3 + r3.getHeight();
                        int height7 = p3cVar.getHeight();
                        uw5 uw5Var6 = this.n;
                        if (height6 > (((height7 - uw5Var6.b) - uw5Var6.d) - bm.M(78.0f)) - textView.getHeight()) {
                            int height8 = p3cVar.getHeight();
                            uw5 uw5Var7 = this.n;
                            this.Z = (((((height8 - uw5Var7.b) - uw5Var7.d) - bm.M(78.0f)) - textView.getHeight()) - r1) - this.R.getHeight();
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
        rs1 rs1Var = this.e;
        float positionAnimated = rs1Var.getPositionAnimated();
        float X1 = bm.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = bm.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.W;
                this.Y = f;
                float height = f + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                p3c p3cVar = this.b;
                int height2 = p3cVar.getHeight();
                uw5 uw5Var = this.n;
                if (height > ((height2 - uw5Var.b) - uw5Var.d) - bm.M(66.0f)) {
                    int height3 = p3cVar.getHeight();
                    uw5 uw5Var2 = this.n;
                    this.Y = ((((height3 - uw5Var2.b) - uw5Var2.d) - bm.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.K.setTranslationX(bm.U1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + X12);
        this.K.setTranslationY(bm.U1(this.W, this.Y, this.c0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.T;
        p3c p3cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            cr8 cr8Var = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((X12 + 0.0f) + cr8Var.getLeft())) - bm.M(8.0f)) - this.T.getLeft());
            } else {
                viewGroup2.setTranslationX((((X12 + 0.0f) + (cr8Var.d3() ? bm.M(48.0f) : 0)) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = p3cVar2.getMeasuredWidth() - (this.T.getX() - X12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - p3cVar2.getTop());
            this.T.setAlpha(this.y);
            float U1 = bm.U1(0.75f, 1.0f, this.y);
            this.T.setScaleX(U1);
            this.T.setScaleY(U1);
        }
        this.J.setTranslationX(bm.U1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + X1);
        this.J.setTranslationY(bm.U1(this.W, this.Z, this.c0 ? 1.0f : this.y));
        if (this.R != null) {
            int e2 = this.J.e2(this.P);
            this.J.W1(e2);
            float V1 = this.J.V1(e2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            q3c q3cVar = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((X1 + 0.0f) + q3cVar.getLeft())) - bm.M(8.0f)) - this.R.getLeft());
            } else {
                viewGroup3.setTranslationX((((X1 + 0.0f) + (q3cVar.d3() ? bm.M(48.0f) : 0)) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = p3cVar2.getMeasuredWidth() - (this.R.getX() - X12);
            this.R.setTranslationY(((this.J.getY() + ((int) V1)) - this.R.getTop()) - p3cVar2.getTop());
            this.R.setAlpha(this.y);
            float U12 = bm.U1(0.75f, 1.0f, this.y);
            this.R.setScaleX(U12);
            this.R.setScaleY(U12);
        }
        if (this.c0) {
            this.K.setAlpha(this.y);
            this.J.setAlpha(this.y);
        }
        if (this.Q != null) {
            float max = X12 + Math.max(0.0f, ((this.K.getBoundsLeft() + this.K.getBoundsRight()) / 2.0f) - (this.Q.getWidth() * 0.8f));
            this.Q.setTranslationX(max);
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + bm.M(22.0f)) - p3cVar2.getTop()));
            this.Q.setAlpha(this.y);
            View windowView = this.Q.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(X1);
        textView.setAlpha(this.y);
        ac7 ac7Var = this.h;
        ac7Var.setSelectedTab(positionAnimated);
        ac7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        p3c p3cVar = this.b;
        setContentView(p3cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = rv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        bm.m(attributes);
        window.setAttributes(attributes);
        p3cVar.setSystemUiVisibility(1284);
        bm.m3(p3cVar, !cyb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            j3a.d(new f9b(this, (byte) 9));
            this.O = true;
            a(true, null);
        }
    }
}
