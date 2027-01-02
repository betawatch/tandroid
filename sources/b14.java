// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b14 extends FrameLayout implements xue, fq7 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final /* synthetic */ d24 K;
    public int a;
    public int b;
    public final p39 c;
    public final nka d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final xm8 r;
    public k5c s;
    public k5c w;
    public x04 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(d24 d24Var, Context context) {
        super(context);
        this.K = d24Var;
        ewe eweVar = fwe.a;
        p39 p39Var = new p39(context);
        this.c = p39Var;
        p39Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = eve.Ff;
        ave aveVar = d24Var.d2;
        fwe.s(p39Var, i, aveVar, PorterDuff.Mode.SRC_ATOP);
        addView(p39Var, f2i.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.d = nkaVar;
        nkaVar.setTextSize(15);
        fwe.W(nkaVar, i, aveVar);
        nkaVar.setTypeface(pm.o());
        nkaVar.setOnClickListener(new a14(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        fwe.X(textView, i, aveVar);
        textView.setTypeface(pm.o());
        int M = pm.M(8.0f);
        int i2 = eve.yf;
        ShapeDrawable Z = eve.Z(M, eve.q1(0.12f, d24Var.x(i2)));
        bwe K = fwe.K(0.12f, i2);
        textView.setBackground(Z);
        fwe.j(textView, Z, K, null, aveVar);
        textView.setPadding(pm.M(6.0f), pm.M(1.5f), pm.M(6.0f), pm.M(1.5f));
        textView.setText(md6.M0(2131749086, null));
        nkaVar.setEllipsizeByGradient(true);
        addView(nkaVar, f2i.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, f2i.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new a14(this, (byte) 1));
        addView(frameLayout, f2i.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(md6.M0(2131754479, null));
        fwe.X(textView2, eve.Bi, aveVar);
        int i3 = eve.xi;
        textView2.setBackground(wue.d(d24Var.x(i3), d24Var.x(eve.zi), 16.0f));
        textView2.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new a14(this, (byte) 2));
        frameLayout.addView(textView2, f2i.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setText(md6.M0(2131744238, null));
        fwe.X(textView3, eve.Ai, aveVar);
        textView3.setBackground(wue.d(0, d24Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(pm.M(4.0f));
        textView3.setOnClickListener(new a14(this, (byte) 3));
        frameLayout.addView(textView3, f2i.h(-2.0f, 26.0f, 8388661));
        xm8 xm8Var = new xm8(pm.M(16.0f), aveVar, context, false);
        this.r = xm8Var;
        xm8Var.setIcon(R.raw.unlock_icon);
        xm8Var.b(md6.M0(2131743227, null), new a14(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xm8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pm.M(1.0f);
            marginLayoutParams.topMargin = pm.M(1.0f);
            int M2 = pm.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) xm8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = pm.M(5.0f);
            marginLayoutParams2.topMargin = pm.M(-0.5f);
            xm8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, f2i.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        x04 x04Var = this.x;
        if (x04Var == null) {
            return;
        }
        boolean z2 = x04Var.f;
        d24 d24Var = this.K;
        byte b = (this.x.e || yhf.h(d24Var.g1).p() || d24Var.Y0) ? this.x.g ? z2 || d24Var.t1.contains(Long.valueOf(x04Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
        if ((b == 0) != (this.I == 0)) {
            requestLayout();
        }
        this.I = b;
        AnimatorSet animatorSet = this.J;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.J = null;
        }
        boolean z3 = b == 1;
        xm8 xm8Var = this.r;
        xm8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        nka nkaVar = this.d;
        p39 p39Var = this.c;
        if (!z) {
            p39Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            p39Var.setTranslationX(b == 1 ? 0.0f : -pm.M(16.0f));
            nkaVar.setTranslationX(b == 1 ? pm.M(16.0f) : 0.0f);
            xm8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            xm8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            xm8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            xm8Var.setVisibility(b == 1 ? 0 : 8);
            textView.setAlpha(b == 2 ? 1.0f : 0.0f);
            textView.setScaleX(b == 2 ? 1.0f : 0.6f);
            textView.setScaleY(b == 2 ? 1.0f : 0.6f);
            textView.setVisibility(b == 2 ? 0 : 8);
            textView2.setAlpha(b == 3 ? 1.0f : 0.0f);
            textView2.setScaleX(b == 3 ? 1.0f : 0.6f);
            textView2.setScaleY(b == 3 ? 1.0f : 0.6f);
            textView2.setVisibility(b == 3 ? 0 : 8);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.J = animatorSet2;
        if (b == 1) {
            f = 0.0f;
            c = 0;
        } else {
            c = 0;
            f = -pm.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? pm.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(xm8Var, (Property<xm8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(xm8Var, (Property<xm8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xm8Var, (Property<xm8, Float>) property4, fArr6);
        float[] fArr7 = new float[1];
        fArr7[c] = b == 2 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, fArr7);
        float[] fArr8 = new float[1];
        fArr8[c] = b == 2 ? 1.0f : 0.6f;
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, fArr8);
        float[] fArr9 = new float[1];
        fArr9[c] = b == 2 ? 1.0f : 0.6f;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property4, fArr9);
        float[] fArr10 = new float[1];
        fArr10[c] = b == 3 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr10);
        float[] fArr11 = new float[1];
        fArr11[c] = b == 3 ? 1.0f : 0.6f;
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr11);
        float[] fArr12 = new float[1];
        fArr12[c] = b == 3 ? 1.0f : 0.6f;
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, fArr12);
        Animator[] animatorArr = new Animator[12];
        animatorArr[c] = ofFloat;
        animatorArr[1] = ofFloat2;
        animatorArr[2] = ofFloat3;
        animatorArr[3] = ofFloat4;
        animatorArr[4] = ofFloat5;
        animatorArr[5] = ofFloat6;
        animatorArr[6] = ofFloat7;
        animatorArr[7] = ofFloat8;
        animatorArr[8] = ofFloat9;
        animatorArr[9] = ofFloat10;
        animatorArr[10] = ofFloat11;
        animatorArr[11] = ofFloat12;
        animatorSet2.playTogether(animatorArr);
        this.J.addListener(new bw1(this, b, (byte) 1));
        this.J.setDuration(250L);
        this.J.setInterpolator(new OvershootInterpolator(1.02f));
        this.J.start();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jpd q0;
        jpd q02;
        d24 d24Var = this.K;
        int i3 = d24Var.g1;
        if (i == jq7.D0) {
            byte b = 5;
            if (this.s != null && (q02 = ut6.e0(i3).q0(this.s.id)) != null && q02.set != null) {
                e eVar = d24Var.c2;
                if (eVar == null) {
                    eVar = new sv0(this, b);
                }
                wy3.A0(eVar, q02, true, null, new mw3((Object) this, (byte) 9));
                this.s = null;
            }
            if (this.w == null || (q0 = ut6.e0(i3).q0(this.w.id)) == null || q0.set == null) {
                return;
            }
            e eVar2 = d24Var.c2;
            if (eVar2 == null) {
                eVar2 = new sv0(this, b);
            }
            e eVar3 = eVar2;
            yw3 yw3Var = new yw3(this, q0, (byte) 4);
            Pattern pattern = wy3.O1;
            if (eVar3.getFragmentView() != null) {
                ut6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), q0, null, 0, eVar3, null, true, true, yw3Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.K.g1).n(this, jq7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.x(eve.X6));
            }
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, this.H);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = pm.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        nka nkaVar = this.d;
        nkaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(pm.M(4.0f) + nkaVar.getTextWidth());
            float M2 = pm.M(4.0f) + (nkaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = pm.M(this.I == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.I == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        d24 d24Var = this.K;
        try {
            int x = d24Var.x(eve.xi);
            int x2 = d24Var.x(eve.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    eve.G1(textView.getBackground(), x, false);
                    eve.G1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    eve.G1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
