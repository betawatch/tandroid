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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ecc extends Dialog {
    public float H;
    public final x95 I;
    public final jn0 J;
    public ug7 K;
    public boolean L;
    public ccc M;
    public wx8 N;
    public bf2 O;
    public float P;
    public float Q;
    public boolean R;
    public int S;
    public hk9 T;
    public ViewGroup U;
    public float V;
    public ViewGroup W;
    public float X;
    public float Y;
    public float Z;
    public final f6c a;
    public boolean a0;
    public final bcc b;
    public float b0;
    public final bcc c;
    public float c0;
    public final bcc d;
    public boolean d0;
    public final jt1 e;
    public boolean e0;
    public final TextView f;
    public boolean f0;
    public sv1 g0;
    public final th7 h;
    public ValueAnimator h0;
    public ValueAnimator i0;
    public u16 n;
    public Bitmap r;
    public BitmapShader s;
    public Paint w;
    public Matrix x;
    public float y;

    public ecc(Activity activity, f6c f6cVar) {
        super(activity, R.style.TransparentDialog);
        this.n = u16.e;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.V = -1.0f;
        this.X = -1.0f;
        this.e0 = false;
        this.a = f6cVar;
        bcc bccVar = new bcc(this, activity, (byte) 0);
        this.b = bccVar;
        bccVar.setOnClickListener(new wya(this, (byte) 23));
        x95 x95Var = new x95();
        this.I = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.J = jn0Var;
        jn0Var.h = new s3d(bccVar);
        jn0Var.i = bccVar;
        bcc bccVar2 = new bcc(this, activity, (byte) 1);
        this.c = bccVar2;
        bccVar2.setClipToPadding(false);
        bccVar.addView(bccVar2, zdf.e(-1, -1, v18.D1));
        jt1 jt1Var = new jt1((byte) 9, activity, this);
        this.e = jt1Var;
        jt1Var.setAdapter(new ap0((byte) 8, activity, this));
        bccVar2.addView(jt1Var, zdf.e(-1, -1, v18.D1));
        bcc bccVar3 = new bcc(this, activity, (byte) 2);
        this.d = bccVar3;
        bccVar2.addView(bccVar3, zdf.e(-1, -1, v18.D1));
        th7 th7Var = new th7(activity, f6cVar);
        this.h = th7Var;
        th7Var.a(0, on6.M0(2131743589, null));
        th7Var.a(1, on6.M0(2131743590, null));
        bccVar2.addView(th7Var, zdf.e(-1, 66, 80));
        th7Var.setOnTabClick(new nx9(jt1Var, (byte) 22));
        hn0 c = jn0Var.c(th7Var, null, false);
        c.q(pfe.k(f6cVar));
        c.W.e = true;
        c.r(cm.M(8.0f));
        c.s(cm.M(16.0f));
        th7Var.setBackground(c);
        TextView textView = new TextView(activity);
        this.f = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(th7Var.getColor());
        textView.setText(on6.M0(2131743591, null));
        textView.setGravity(17);
        bccVar2.addView(textView, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 66.0f));
        d99 d99Var = new d99((Object) this, (byte) 17);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(bccVar, d99Var);
    }

    public final void a(boolean z, lb8 lb8Var) {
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zbc
            public final /* synthetic */ ecc b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                byte b3 = b;
                ecc eccVar = this.b;
                switch (b3) {
                    case 0:
                        eccVar.y = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        eccVar.b.invalidate();
                        eccVar.c.invalidate();
                        eccVar.e();
                        break;
                    default:
                        eccVar.H = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.h0.addListener(new px((Object) this, z, (Object) lb8Var, (byte) 15));
        long j = !z ? 330L : 520L;
        ValueAnimator valueAnimator3 = this.h0;
        i83 i83Var = i83.h;
        valueAnimator3.setInterpolator(i83Var);
        this.h0.setDuration(j);
        this.h0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.i0 = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zbc
            public final /* synthetic */ ecc b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b3 = b2;
                ecc eccVar = this.b;
                switch (b3) {
                    case 0:
                        eccVar.y = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        eccVar.b.invalidate();
                        eccVar.c.invalidate();
                        eccVar.e();
                        break;
                    default:
                        eccVar.H = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        break;
                }
            }
        });
        this.i0.addListener(new tsa((byte) 7, this, z));
        this.i0.setDuration((long) (j * 1.5f));
        this.i0.setInterpolator(i83Var);
        this.i0.start();
    }

    public final void b(boolean z) {
        bf2 bf2Var;
        hk9 hk9Var;
        if (z && (hk9Var = this.T) != null && hk9Var.getReactionsWindow() != null && !this.T.getReactionsWindow().r) {
            this.T.b();
            return;
        }
        if (this.e0) {
            return;
        }
        this.e0 = true;
        this.a0 = false;
        jt1 jt1Var = this.e;
        jt1Var.l();
        boolean z2 = jt1Var.getCurrentPosition() == 1;
        if (!z) {
            bf2 bf2Var2 = this.O;
            if (bf2Var2 != null) {
                bf2Var2.setVisibility(0);
                bf2 bf2Var3 = this.O;
                bf2Var3.i6 = -1;
                bf2Var3.invalidate();
            }
        } else if (z2 && (bf2Var = this.O) != null) {
            bf2Var.setVisibility(4);
            this.O.invalidate();
        }
        this.f0 = !z;
        d();
        a(false, new lb8((byte) 19, (Object) this, z2));
        this.b.invalidate();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.a0) {
            return;
        }
        bcc bccVar = this.b;
        if (bccVar.getWidth() > 0) {
            bf2 bf2Var = this.O;
            if (bf2Var != null) {
                int[] iArr = new int[2];
                bf2Var.getLocationOnScreen(iArr);
                int i = iArr[0];
                u16 u16Var = this.n;
                this.Y = i - u16Var.a;
                float f = iArr[1] - u16Var.b;
                this.Z = f;
                if (!this.d0) {
                    this.d0 = true;
                    this.b0 = f;
                    if (this.W != null) {
                        float height = f + this.O.getHeight() + this.W.getHeight();
                        int height2 = bccVar.getHeight();
                        u16 u16Var2 = this.n;
                        if (height > ((height2 - u16Var2.b) - u16Var2.d) - cm.M(66.0f)) {
                            int height3 = bccVar.getHeight();
                            u16 u16Var3 = this.n;
                            this.b0 = ((((height3 - u16Var3.b) - u16Var3.d) - cm.M(66.0f)) - this.O.getHeight()) - this.W.getHeight();
                        }
                    }
                    int f2 = this.M.f2(this.S);
                    this.M.X1(f2);
                    float W1 = this.M.W1(f2);
                    float f3 = this.Z;
                    this.c0 = f3;
                    float f4 = (int) W1;
                    float f5 = f3 + f4;
                    int height4 = bccVar.getHeight();
                    u16 u16Var4 = this.n;
                    int M = ((height4 - u16Var4.b) - u16Var4.d) - cm.M(78.0f);
                    TextView textView = this.f;
                    if (f5 > M - textView.getHeight()) {
                        int height5 = bccVar.getHeight();
                        u16 u16Var5 = this.n;
                        this.c0 = ((((height5 - u16Var5.b) - u16Var5.d) - cm.M(78.0f)) - textView.getHeight()) - r1;
                    }
                    if (this.U != null) {
                        float height6 = this.c0 + f4 + r3.getHeight();
                        int height7 = bccVar.getHeight();
                        u16 u16Var6 = this.n;
                        if (height6 > (((height7 - u16Var6.b) - u16Var6.d) - cm.M(78.0f)) - textView.getHeight()) {
                            int height8 = bccVar.getHeight();
                            u16 u16Var7 = this.n;
                            this.c0 = (((((height8 - u16Var7.b) - u16Var7.d) - cm.M(78.0f)) - textView.getHeight()) - r1) - this.U.getHeight();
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
        jt1 jt1Var = this.e;
        float positionAnimated = jt1Var.getPositionAnimated();
        float X1 = cm.X1(positionAnimated, 0, -jt1Var.getWidth());
        float X12 = cm.X1(positionAnimated, jt1Var.getWidth(), 0);
        if (this.a0) {
            ViewGroup viewGroup = this.W;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                float f = this.Z;
                this.b0 = f;
                float height = f + this.O.getHeight() + actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                bcc bccVar = this.b;
                int height2 = bccVar.getHeight();
                u16 u16Var = this.n;
                if (height > ((height2 - u16Var.b) - u16Var.d) - cm.M(66.0f)) {
                    int height3 = bccVar.getHeight();
                    u16 u16Var2 = this.n;
                    this.b0 = ((((height3 - u16Var2.b) - u16Var2.d) - cm.M(66.0f)) - this.O.getHeight()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight();
                }
            }
        }
        this.N.setTranslationX(cm.U1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + X12);
        this.N.setTranslationY(cm.U1(this.Z, this.b0, this.f0 ? 1.0f : this.y));
        ViewGroup viewGroup2 = this.W;
        bcc bccVar2 = this.d;
        if (viewGroup2 != null) {
            boolean z = this.L;
            wx8 wx8Var = this.N;
            if (z) {
                viewGroup2.setTranslationX(((this.N.getPollButtonsLeft() + ((X12 + 0.0f) + wx8Var.getLeft())) - cm.M(8.0f)) - this.W.getLeft());
            } else {
                viewGroup2.setTranslationX((((X12 + 0.0f) + (wx8Var.f3() ? cm.M(48.0f) : 0)) + this.N.getLeft()) - this.W.getLeft());
            }
            this.X = bccVar2.getMeasuredWidth() - (this.W.getX() - X12);
            this.W.setTranslationY(((this.N.getY() + this.N.getHeight()) - this.W.getTop()) - bccVar2.getTop());
            this.W.setAlpha(this.y);
            float U1 = cm.U1(0.75f, 1.0f, this.y);
            this.W.setScaleX(U1);
            this.W.setScaleY(U1);
        }
        this.M.setTranslationX(cm.U1(this.Y, 0.0f, this.f0 ? 1.0f : this.y) + X1);
        this.M.setTranslationY(cm.U1(this.Z, this.c0, this.f0 ? 1.0f : this.y));
        if (this.U != null) {
            int f2 = this.M.f2(this.S);
            this.M.X1(f2);
            float W1 = this.M.W1(f2);
            boolean z2 = this.L;
            ViewGroup viewGroup3 = this.U;
            ccc cccVar = this.M;
            if (z2) {
                viewGroup3.setTranslationX(((this.M.getPollButtonsLeft() + ((X1 + 0.0f) + cccVar.getLeft())) - cm.M(8.0f)) - this.U.getLeft());
            } else {
                viewGroup3.setTranslationX((((X1 + 0.0f) + (cccVar.f3() ? cm.M(48.0f) : 0)) + this.M.getLeft()) - this.U.getLeft());
            }
            this.V = bccVar2.getMeasuredWidth() - (this.U.getX() - X12);
            this.U.setTranslationY(((this.M.getY() + ((int) W1)) - this.U.getTop()) - bccVar2.getTop());
            this.U.setAlpha(this.y);
            float U12 = cm.U1(0.75f, 1.0f, this.y);
            this.U.setScaleX(U12);
            this.U.setScaleY(U12);
        }
        if (this.f0) {
            this.N.setAlpha(this.y);
            this.M.setAlpha(this.y);
        }
        if (this.T != null) {
            float max = X12 + Math.max(0.0f, ((this.N.getBoundsLeft() + this.N.getBoundsRight()) / 2.0f) - (this.T.getWidth() * 0.8f));
            this.T.setTranslationX(max);
            this.T.setTranslationY(Math.max(0.0f, ((this.N.getY() - this.T.getHeight()) + cm.M(22.0f)) - bccVar2.getTop()));
            this.T.setAlpha(this.y);
            View windowView = this.T.getWindowView();
            if (windowView != null) {
                windowView.setTranslationX(max);
                windowView.setAlpha(this.y);
            }
        }
        TextView textView = this.f;
        textView.setTranslationX(X1);
        textView.setAlpha(this.y);
        th7 th7Var = this.h;
        th7Var.setSelectedTab(positionAnimated);
        th7Var.setAlpha(this.y);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        bcc bccVar = this.b;
        setContentView(bccVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = v18.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = i | (-1945959040);
        cm.m(attributes);
        window.setAttributes(attributes);
        bccVar.setSystemUiVisibility(1284);
        cm.m3(bccVar, !j6c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cm.N1(getContext())) {
            super.show();
            cba.d(new bhb(this, (byte) 9));
            this.R = true;
            a(true, null);
        }
    }
}
