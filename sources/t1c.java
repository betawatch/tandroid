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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t1c extends Dialog {
    public float E;
    public final r45 F;
    public final tm0 G;
    public ca7 H;
    public boolean I;
    public r1c J;
    public zp8 K;
    public td2 L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public ec9 Q;
    public ViewGroup R;
    public float S;
    public ViewGroup T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public float Y;
    public float Z;
    public final ewb a;
    public boolean a0;
    public final q1c b;
    public boolean b0;
    public final q1c c;
    public boolean c0;
    public final q1c d;
    public av1 d0;
    public final rs1 e;
    public ValueAnimator e0;
    public final TextView f;
    public ValueAnimator f0;
    public final cb7 h;
    public xv5 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public t1c(Activity activity, ewb ewbVar) {
        super(activity, R.style.TransparentDialog);
        this.n = xv5.e;
        this.M = 0.0f;
        this.N = 0.0f;
        this.S = -1.0f;
        this.U = -1.0f;
        this.b0 = false;
        this.a = ewbVar;
        q1c q1cVar = new q1c(this, activity, (byte) 0);
        this.b = q1cVar;
        q1cVar.setOnClickListener(new opa(this, (byte) 24));
        r45 r45Var = new r45();
        this.F = r45Var;
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.G = tm0Var;
        tm0Var.h = new frc(q1cVar);
        tm0Var.i = q1cVar;
        q1c q1cVar2 = new q1c(this, activity, (byte) 1);
        this.c = q1cVar2;
        q1cVar2.setClipToPadding(false);
        q1cVar.addView(q1cVar2, b1f.e(-1, -1, ru7.D1));
        rs1 rs1Var = new rs1((byte) 9, activity, this);
        this.e = rs1Var;
        rs1Var.setAdapter(new ko0((byte) 8, activity, this));
        q1cVar2.addView(rs1Var, b1f.e(-1, -1, ru7.D1));
        q1c q1cVar3 = new q1c(this, activity, (byte) 2);
        this.d = q1cVar3;
        q1cVar2.addView(q1cVar3, b1f.e(-1, -1, ru7.D1));
        cb7 cb7Var = new cb7(activity, ewbVar);
        this.h = cb7Var;
        cb7Var.a(0, jh6.M0(2131743641, null));
        cb7Var.a(1, jh6.M0(2131743642, null));
        q1cVar2.addView(cb7Var, b1f.e(-1, 66, 80));
        byte b = 21;
        cb7Var.setOnTabClick(new ox9(rs1Var, b));
        rm0 c = tm0Var.c(cb7Var, null, false);
        c.q(o2e.k(ewbVar));
        c.T.e = true;
        c.r(am.M(8.0f));
        c.s(am.M(16.0f));
        cb7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(cb7Var.getColor());
        textView.setText(jh6.M0(2131743643, null));
        textView.setGravity(17);
        q1cVar2.addView(textView, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        q79 q79Var = new q79(this, b);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(q1cVar, q79Var);
    }

    public final void a(boolean z, cb8 cb8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: n1c
            public final /* synthetic */ t1c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                t1c t1cVar = this.b;
                switch (b3) {
                    case 0:
                        t1cVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        t1cVar.b.invalidate();
                        t1cVar.c.invalidate();
                        t1cVar.e();
                        break;
                    default:
                        t1cVar.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.e0.addListener(new mx((Object) this, z, (Object) cb8Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.e0;
        r63 r63Var = r63.h;
        valueAnimator3.setInterpolator(r63Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: n1c
            public final /* synthetic */ t1c b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                t1c t1cVar = this.b;
                switch (b3) {
                    case 0:
                        t1cVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        t1cVar.b.invalidate();
                        t1cVar.c.invalidate();
                        t1cVar.e();
                        break;
                    default:
                        t1cVar.E = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.f0.addListener(new z8a((byte) 8, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(r63Var);
        this.f0.start();
    }

    public final void b(boolean z) {
        td2 td2Var;
        ec9 ec9Var;
        if (z && (ec9Var = this.Q) != null && ec9Var.getReactionsWindow() != null && !this.Q.getReactionsWindow().r) {
            this.Q.b();
            return;
        }
        if (this.b0) {
            return;
        }
        this.b0 = true;
        this.X = false;
        rs1 rs1Var = this.e;
        rs1Var.h();
        boolean z2 = rs1Var.getCurrentPosition() == 1;
        if (!z) {
            td2 td2Var2 = this.L;
            if (td2Var2 != null) {
                td2Var2.setVisibility(0);
                td2 td2Var3 = this.L;
                td2Var3.e6 = -1;
                td2Var3.invalidate();
            }
        } else if (z2 && (td2Var = this.L) != null) {
            td2Var.setVisibility(4);
            this.L.invalidate();
        }
        this.c0 = !z;
        d();
        a(false, new cb8((byte) 19, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.X) {
            return;
        }
        q1c q1cVar = this.b;
        if (q1cVar.getWidth() > 0) {
            td2 td2Var = this.L;
            if (td2Var != null) {
                int[] iArr = new int[2];
                td2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                xv5 xv5Var = this.n;
                this.V = i - xv5Var.a;
                float f = iArr[1] - xv5Var.b;
                this.W = f;
                if (!this.a0) {
                    this.a0 = true;
                    this.Y = f;
                    if (this.T != null) {
                        float height = f + this.L.getHeight() + this.T.getHeight();
                        int height2 = q1cVar.getHeight();
                        xv5 xv5Var2 = this.n;
                        if (height > ((height2 - xv5Var2.b) - xv5Var2.d) - am.M(66.0f)) {
                            int height3 = q1cVar.getHeight();
                            xv5 xv5Var3 = this.n;
                            this.Y = ((((height3 - xv5Var3.b) - xv5Var3.d) - am.M(66.0f)) - this.L.getHeight()) - this.T.getHeight();
                        }
                    }
                    int g2 = this.J.g2(this.P);
                    this.J.Z1(g2);
                    float Y1 = this.J.Y1(g2);
                    float f2 = this.W;
                    this.Z = f2;
                    float f3 = (int) Y1;
                    float f4 = f2 + f3;
                    int height4 = q1cVar.getHeight();
                    xv5 xv5Var4 = this.n;
                    int M = ((height4 - xv5Var4.b) - xv5Var4.d) - am.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = q1cVar.getHeight();
                        xv5 xv5Var5 = this.n;
                        this.Z = ((((height5 - xv5Var5.b) - xv5Var5.d) - am.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.R != null) {
                        float height6 = this.Z + f3 + r3.getHeight();
                        int height7 = q1cVar.getHeight();
                        xv5 xv5Var6 = this.n;
                        if (height6 > (((height7 - xv5Var6.b) - xv5Var6.d) - am.M(78.0f)) - textView.getHeight()) {
                            int height8 = q1cVar.getHeight();
                            xv5 xv5Var7 = this.n;
                            this.Z = (((((height8 - xv5Var7.b) - xv5Var7.d) - am.M(78.0f)) - textView.getHeight()) - r1) - this.R.getHeight();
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
        float X1 = am.X1(positionAnimated, 0, -rs1Var.getWidth());
        float X12 = am.X1(positionAnimated, rs1Var.getWidth(), 0);
        if (this.X) {
            ViewGroup viewGroup = this.T;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.W;
                this.Y = f;
                float height = f + this.L.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                q1c q1cVar = this.b;
                int height2 = q1cVar.getHeight();
                xv5 xv5Var = this.n;
                if (height > ((height2 - xv5Var.b) - xv5Var.d) - am.M(66.0f)) {
                    int height3 = q1cVar.getHeight();
                    xv5 xv5Var2 = this.n;
                    this.Y = ((((height3 - xv5Var2.b) - xv5Var2.d) - am.M(66.0f)) - this.L.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.K.setTranslationX(am.U1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + X12);
        this.K.setTranslationY(am.U1(this.W, this.Y, this.c0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.T;
        q1c q1cVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.I;
            zp8 zp8Var = this.K;
            if (z) {
                viewGroup2.setTranslationX(((this.K.getPollButtonsLeft() + ((X12 + 0.0f) + zp8Var.getLeft())) - am.M(8.0f)) - this.T.getLeft());
            } else {
                viewGroup2.setTranslationX((((X12 + 0.0f) + (zp8Var.d3() ? am.M(48.0f) : 0)) + this.K.getLeft()) - this.T.getLeft());
            }
            this.U = q1cVar2.getMeasuredWidth() - (this.T.getX() - X12);
            this.T.setTranslationY(((this.K.getY() + this.K.getHeight()) - this.T.getTop()) - q1cVar2.getTop());
            this.T.setAlpha(this.y);
            float U1 = am.U1(0.75f, 1.0f, this.y);
            this.T.setScaleX(U1);
            this.T.setScaleY(U1);
        }
        this.J.setTranslationX(am.U1(this.V, 0.0f, this.c0 ? 1.0f : this.y) + X1);
        this.J.setTranslationY(am.U1(this.W, this.Z, this.c0 ? 1.0f : this.y));
        if (this.R != null) {
            int g2 = this.J.g2(this.P);
            this.J.Z1(g2);
            float Y1 = this.J.Y1(g2);
            boolean z2 = this.I;
            ViewGroup viewGroup3 = this.R;
            r1c r1cVar = this.J;
            if (z2) {
                viewGroup3.setTranslationX(((this.J.getPollButtonsLeft() + ((X1 + 0.0f) + r1cVar.getLeft())) - am.M(8.0f)) - this.R.getLeft());
            } else {
                viewGroup3.setTranslationX((((X1 + 0.0f) + (r1cVar.d3() ? am.M(48.0f) : 0)) + this.J.getLeft()) - this.R.getLeft());
            }
            this.S = q1cVar2.getMeasuredWidth() - (this.R.getX() - X12);
            this.R.setTranslationY(((this.J.getY() + ((int) Y1)) - this.R.getTop()) - q1cVar2.getTop());
            this.R.setAlpha(this.y);
            float U12 = am.U1(0.75f, 1.0f, this.y);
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
            this.Q.setTranslationY(Math.max(0.0f, ((this.K.getY() - this.Q.getHeight()) + am.M(22.0f)) - q1cVar2.getTop()));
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
        cb7 cb7Var = this.h;
        cb7Var.setSelectedTab(positionAnimated);
        cb7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        q1c q1cVar = this.b;
        setContentView(q1cVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ru7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        am.m(attributes);
        window.setAttributes(attributes);
        q1cVar.setSystemUiVisibility(1284);
        am.m3(q1cVar, !jwb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (am.N1(getContext())) {
            super.show();
            a2a.d(new p7b(this, (byte) 9));
            this.O = true;
            a(true, null);
        }
    }
}
