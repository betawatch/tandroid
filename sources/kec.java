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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kec extends Dialog {
    public float H;
    public final gb5 I;
    public final ko0 J;
    public fi7 K;
    public boolean L;
    public iec M;
    public jz8 N;
    public eg2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public bm9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final h8c a;
    public boolean a0;
    public final hec b;
    public float b0;
    public final hec c;
    public float c0;
    public final hec d;
    public boolean d0;
    public final gu1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public qw1 g0;
    public final ej7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public b36 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public kec(Activity activity, h8c h8cVar) {
        super(activity, R.style.TransparentDialog);
        this.n = b36.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = h8cVar;
        hec hecVar = new hec(this, activity, (byte) 0);
        this.b = hecVar;
        byte b = 25;
        hecVar.setOnClickListener(new rxa(this, b));
        gb5 gb5Var = new gb5();
        this.I = gb5Var;
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.J = ko0Var;
        ko0Var.h = new c6d(hecVar);
        ko0Var.i = hecVar;
        hec hecVar2 = new hec(this, activity, (byte) 1);
        this.c = hecVar2;
        hecVar2.setClipToPadding(false);
        hecVar.addView(hecVar2, mgf.e(-1, -1, j38.D1));
        gu1 gu1Var = new gu1((byte) 9, activity, this);
        this.e = gu1Var;
        gu1Var.setAdapter(new aq0((byte) 8, activity, this));
        hecVar2.addView(gu1Var, mgf.e(-1, -1, j38.D1));
        hec hecVar3 = new hec(this, activity, (byte) 2);
        this.d = hecVar3;
        hecVar2.addView(hecVar3, mgf.e(-1, -1, j38.D1));
        ej7 ej7Var = new ej7(activity, h8cVar);
        this.h = ej7Var;
        ej7Var.a(0, xo6.M0(2131743513, null));
        ej7Var.a(1, xo6.M0(2131743514, null));
        hecVar2.addView(ej7Var, mgf.e(-1, 66, 80));
        ej7Var.setOnTabClick(new fz9(gu1Var, b));
        io0 c = ko0Var.c(ej7Var, null, false);
        c.q(fie.k(h8cVar));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        ej7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(ej7Var.getColor());
        textView.setText(xo6.M0(2131743515, null));
        textView.setGravity(17);
        hecVar2.addView(textView, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        r39 r39Var = new r39((Object) this, (byte) 21);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(hecVar, r39Var);
    }

    public final void a(boolean z, ad8 ad8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: eec
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                kec kecVar = this.b;
                switch (b3) {
                    case 0:
                        kecVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        kecVar.b.invalidate();
                        kecVar.c.invalidate();
                        kecVar.e();
                        break;
                    default:
                        kecVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new qy((Object) this, z, (Object) ad8Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.h0;
        m93 m93Var = m93.h;
        valueAnimator3.setInterpolator(m93Var);
        this.h0.setDuration(j);
        this.h0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: eec
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                kec kecVar = this.b;
                switch (b3) {
                    case 0:
                        kecVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        kecVar.b.invalidate();
                        kecVar.c.invalidate();
                        kecVar.e();
                        break;
                    default:
                        kecVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.i0.addListener(new kua((byte) 7, this, z));
        this.i0.setDuration((long) (j * 1.5f));
        this.i0.setInterpolator(m93Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        eg2 eg2Var;
        bm9 bm9Var;
        if (z && (bm9Var = this.T) != null && bm9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
            return;
        }
        if (this.e0) {
            return;
        }
        this.e0 = true;
        this.a0 = false;
        gu1 gu1Var = this.e;
        gu1Var.j();
        boolean z2 = gu1Var.getCurrentPosition() == 1;
        if (!z) {
            eg2 eg2Var2 = this.O;
            if (eg2Var2 != null) {
                eg2Var2.setVisibility(0);
                eg2 eg2Var3 = this.O;
                eg2Var3.i6 = -1;
                eg2Var3.invalidate();
            }
        } else if (z2 && (eg2Var = this.O) != null) {
            eg2Var.setVisibility(4);
            this.O.invalidate();
        }
        this.f0 = !z;
        d();
        a(false, new ad8((byte) 19, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.a0) {
            return;
        }
        hec hecVar = this.b;
        if (hecVar.getWidth() > 0) {
            eg2 eg2Var = this.O;
            if (eg2Var != null) {
                int[] iArr = new int[2];
                eg2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                b36 b36Var = this.n;
                this.Y = i - b36Var.a;
                float f = iArr[1] - b36Var.b;
                this.Z = f;
                if (!this.d0) {
                    this.d0 = true;
                    this.b0 = f;
                    if (this.W != null) {
                        float height = f + this.O.getHeight() + this.W.getHeight();
                        int height2 = hecVar.getHeight();
                        b36 b36Var2 = this.n;
                        if (height > ((height2 - b36Var2.b) - b36Var2.d) - cn.M(66.0f)) {
                            int height3 = hecVar.getHeight();
                            b36 b36Var3 = this.n;
                            this.b0 = ((((height3 - b36Var3.b) - b36Var3.d) - cn.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                        }
                    }
                    int i2 = this.M.i2(this.S);
                    this.M.a2(i2);
                    float Z1 = this.M.Z1(i2);
                    float f2 = this.Z;
                    this.c0 = f2;
                    float f3 = (int) Z1;
                    float f4 = f2 + f3;
                    int height4 = hecVar.getHeight();
                    b36 b36Var4 = this.n;
                    int M = ((height4 - b36Var4.b) - b36Var4.d) - cn.M(78.0f);
                    TextView textView = this.f;
                    if (f4 > M - textView.getHeight()) {
                        int height5 = hecVar.getHeight();
                        b36 b36Var5 = this.n;
                        this.c0 = ((((height5 - b36Var5.b) - b36Var5.d) - cn.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.U != null) {
                        float height6 = this.c0 + f3 + r3.getHeight();
                        int height7 = hecVar.getHeight();
                        b36 b36Var6 = this.n;
                        if (height6 > (((height7 - b36Var6.b) - b36Var6.d) - cn.M(78.0f)) - textView.getHeight()) {
                            int height8 = hecVar.getHeight();
                            b36 b36Var7 = this.n;
                            this.c0 = (((((height8 - b36Var7.b) - b36Var7.d) - cn.M(78.0f)) - textView.getHeight()) - r1) - this.U.getHeight();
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
        gu1 gu1Var = this.e;
        float positionAnimated = gu1Var.getPositionAnimated();
        float Y1 = cn.Y1(positionAnimated, 0, -gu1Var.getWidth());
        float Y12 = cn.Y1(positionAnimated, gu1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Z;
                this.b0 = f;
                float height = f + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                hec hecVar = this.b;
                int height2 = hecVar.getHeight();
                b36 b36Var = this.n;
                if (height > ((height2 - b36Var.b) - b36Var.d) - cn.M(66.0f)) {
                    int height3 = hecVar.getHeight();
                    b36 b36Var2 = this.n;
                    this.b0 = ((((height3 - b36Var2.b) - b36Var2.d) - cn.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.N.setTranslationX(cn.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y12);
        this.N.setTranslationY(cn.V1(this.Z, this.b0, this.f0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.W;
        hec hecVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            jz8 jz8Var = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((Y12 + 0.0f) + jz8Var.getLeft())) - cn.M(8.0f)) - this.W.getLeft());
            } else {
                viewGroup2.setTranslationX((((Y12 + 0.0f) + (jz8Var.n3() ? cn.M(48.0f) : 0)) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = hecVar2.getMeasuredWidth() - (this.W.getX() - Y12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - hecVar2.getTop());
            this.W.setAlpha(this.y);
            float V1 = cn.V1(0.75f, 1.0f, this.y);
            this.W.setScaleX(V1);
            this.W.setScaleY(V1);
        }
        this.M.setTranslationX(cn.V1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + Y1);
        this.M.setTranslationY(cn.V1(this.Z, this.c0, this.f0 ? 1.0f : this.y));
        if (this.U != null) {
            int i2 = this.M.i2(this.S);
            this.M.a2(i2);
            float Z1 = this.M.Z1(i2);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            iec iecVar = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((Y1 + 0.0f) + iecVar.getLeft())) - cn.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup3.setTranslationX((((Y1 + 0.0f) + (iecVar.n3() ? cn.M(48.0f) : 0)) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = hecVar2.getMeasuredWidth() - (this.U.getX() - Y12);
            this.U.setTranslationY(((this.M.getY() + ((int) Z1)) - this.U.getTop()) - hecVar2.getTop());
            this.U.setAlpha(this.y);
            float V12 = cn.V1(0.75f, 1.0f, this.y);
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
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + cn.M(22.0f)) - hecVar2.getTop()));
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
        ej7 ej7Var = this.h;
        ej7Var.setSelectedTab(positionAnimated);
        ej7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        hec hecVar = this.b;
        setContentView(hecVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = j38.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        cn.m(attributes);
        window.setAttributes(attributes);
        hecVar.setSystemUiVisibility(1284);
        cn.n3(hecVar, !l8c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            super.show();
            qca.d(new zib(this, (byte) 9));
            this.R = true;
            a(true, null);
        }
    }
}
