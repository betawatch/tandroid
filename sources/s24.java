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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s24 extends FrameLayout implements tue, ss7 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final /* synthetic */ w34 K;
    public int a;
    public int b;
    public final d79 c;
    public final kpa d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final xp8 r;
    public a7c s;
    public a7c w;
    public o24 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s24(w34 w34Var, Context context) {
        super(context);
        this.K = w34Var;
        awe aweVar = bwe.a;
        d79 d79Var = new d79(context);
        this.c = d79Var;
        d79Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = ave.Ff;
        wue wueVar = w34Var.d2;
        bwe.s(d79Var, i, wueVar, PorterDuff.Mode.SRC_ATOP);
        addView(d79Var, g2i.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        kpaVar.setTextSize(15);
        bwe.W(kpaVar, i, wueVar);
        kpaVar.setTypeface(pm.o());
        kpaVar.setOnClickListener(new r24(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        bwe.X(textView, i, wueVar);
        textView.setTypeface(pm.o());
        int M = pm.M(8.0f);
        int i2 = ave.yf;
        ShapeDrawable Z = ave.Z(M, ave.q1(0.12f, w34Var.x(i2)));
        xve K = bwe.K(0.12f, i2);
        textView.setBackground(Z);
        bwe.j(textView, Z, K, null, wueVar);
        textView.setPadding(pm.M(6.0f), pm.M(1.5f), pm.M(6.0f), pm.M(1.5f));
        textView.setText(rf6.M0(2131749086, null));
        kpaVar.setEllipsizeByGradient(true);
        addView(kpaVar, g2i.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, g2i.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new r24(this, (byte) 1));
        addView(frameLayout, g2i.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131754479, null));
        bwe.X(textView2, ave.Bi, wueVar);
        int i3 = ave.xi;
        textView2.setBackground(sue.d(w34Var.x(i3), w34Var.x(ave.zi), 16.0f));
        textView2.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new r24(this, (byte) 2));
        frameLayout.addView(textView2, g2i.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setText(rf6.M0(2131744273, null));
        bwe.X(textView3, ave.Ai, wueVar);
        textView3.setBackground(sue.d(0, w34Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(pm.M(4.0f));
        textView3.setOnClickListener(new r24(this, (byte) 3));
        frameLayout.addView(textView3, g2i.h(-2.0f, 26.0f, 8388661));
        xp8 xp8Var = new xp8(pm.M(16.0f), wueVar, context, false);
        this.r = xp8Var;
        xp8Var.setIcon(R.raw.unlock_icon);
        xp8Var.b(rf6.M0(2131743289, null), new r24(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xp8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pm.M(1.0f);
            marginLayoutParams.topMargin = pm.M(1.0f);
            int M2 = pm.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) xp8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = pm.M(5.0f);
            marginLayoutParams2.topMargin = pm.M(-0.5f);
            xp8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, g2i.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        o24 o24Var = this.x;
        if (o24Var == null) {
            return;
        }
        boolean z2 = o24Var.f;
        w34 w34Var = this.K;
        byte b = (this.x.e || zhf.h(w34Var.g1).p() || w34Var.Y0) ? this.x.g ? z2 || w34Var.t1.contains(Long.valueOf(o24Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        xp8 xp8Var = this.r;
        xp8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        kpa kpaVar = this.d;
        d79 d79Var = this.c;
        if (!z) {
            d79Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            d79Var.setTranslationX(b == 1 ? 0.0f : -pm.M(16.0f));
            kpaVar.setTranslationX(b == 1 ? pm.M(16.0f) : 0.0f);
            xp8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            xp8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            xp8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            xp8Var.setVisibility(b == 1 ? 0 : 8);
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
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? pm.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(xp8Var, (Property<xp8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(xp8Var, (Property<xp8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xp8Var, (Property<xp8, Float>) property4, fArr6);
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
        this.J.addListener(new nw1(this, b, (byte) 1));
        this.J.setDuration(250L);
        this.J.setInterpolator(new OvershootInterpolator(1.02f));
        this.J.start();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dpd q0;
        dpd q02;
        w34 w34Var = this.K;
        int i3 = w34Var.g1;
        if (i == ws7.D0) {
            if (this.s != null && (q02 = cw6.e0(i3).q0(this.s.id)) != null && q02.set != null) {
                e eVar = w34Var.c2;
                if (eVar == null) {
                    eVar = new wv0(this, (byte) 5);
                }
                l04.z0(eVar, q02, true, null, new xx3((Object) this, (byte) 9));
                this.s = null;
            }
            if (this.w == null || (q0 = cw6.e0(i3).q0(this.w.id)) == null || q0.set == null) {
                return;
            }
            e eVar2 = w34Var.c2;
            if (eVar2 == null) {
                eVar2 = new wv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            ly3 ly3Var = new ly3(this, q0, (byte) 4);
            Pattern pattern = l04.O1;
            if (eVar3.getFragmentView() != null) {
                cw6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), q0, null, 0, eVar3, null, true, true, ly3Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.K.g1).n(this, ws7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.x(ave.X6));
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
        kpa kpaVar = this.d;
        kpaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(pm.M(4.0f) + kpaVar.getTextWidth());
            float M2 = pm.M(4.0f) + (kpaVar.getMaxTextWidth() - measuredWidth);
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

    @Override // tue
    public final void updateColors() {
        w34 w34Var = this.K;
        try {
            int x = w34Var.x(ave.xi);
            int x2 = w34Var.x(ave.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    ave.G1(textView.getBackground(), x, false);
                    ave.G1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    ave.G1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
