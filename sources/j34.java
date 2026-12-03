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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j34 extends FrameLayout implements otb, zr7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ r44 H;
    public int a;
    public int b;
    public final n79 c;
    public final tra d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final tp8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public f34 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j34(r44 r44Var, Context context) {
        super(context);
        this.H = r44Var;
        tub tubVar = uub.a;
        n79 n79Var = new n79(context);
        this.c = n79Var;
        n79Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = wtb.Lf;
        rtb rtbVar = r44Var.a2;
        uub.s(n79Var, i, rtbVar, PorterDuff.Mode.SRC_ATOP);
        addView(n79Var, sye.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        tra traVar = new tra(context);
        this.d = traVar;
        traVar.setTextSize(15);
        uub.W(traVar, i, rtbVar);
        traVar.setTypeface(ol.o());
        traVar.setOnClickListener(new i34(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        uub.X(textView, i, rtbVar);
        textView.setTypeface(ol.o());
        int M = ol.M(8.0f);
        int i2 = wtb.Ef;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.12f, r44Var.x(i2)));
        qub K = uub.K(0.12f, i2);
        textView.setBackground(b0);
        uub.j(textView, b0, K, null, rtbVar);
        textView.setPadding(ol.M(6.0f), ol.M(1.5f), ol.M(6.0f), ol.M(1.5f));
        textView.setText(of6.M0(2131749190, null));
        traVar.setEllipsizeByGradient(true);
        addView(traVar, sye.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, sye.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(ol.M(11.0f), ol.M(11.0f), ol.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new i34(this, (byte) 1));
        addView(frameLayout, sye.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(of6.M0(2131754479, null));
        uub.X(textView2, wtb.Ji, rtbVar);
        int i3 = wtb.Fi;
        textView2.setBackground(ntb.d(r44Var.x(i3), r44Var.x(wtb.Hi), 16.0f));
        textView2.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new i34(this, (byte) 2));
        frameLayout.addView(textView2, sye.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ol.o());
        textView3.setText(of6.M0(2131744498, null));
        uub.X(textView3, wtb.Ii, rtbVar);
        textView3.setBackground(ntb.d(0, r44Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(ol.M(4.0f));
        textView3.setOnClickListener(new i34(this, (byte) 3));
        frameLayout.addView(textView3, sye.h(-2.0f, 26.0f, 8388661));
        tp8 tp8Var = new tp8(ol.M(16.0f), rtbVar, context, false);
        this.r = tp8Var;
        tp8Var.setIcon(R.raw.unlock_icon);
        tp8Var.b(of6.M0(2131743517, null), new i34(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tp8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = ol.M(1.0f);
            marginLayoutParams.topMargin = ol.M(1.0f);
            int M2 = ol.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) tp8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = ol.M(5.0f);
            marginLayoutParams2.topMargin = ol.M(-0.5f);
            tp8Var.getChildAt(0).setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, sye.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        f34 f34Var = this.x;
        if (f34Var == null) {
            return;
        }
        boolean z2 = f34Var.f;
        r44 r44Var = this.H;
        byte b = (this.x.e || xgc.h(r44Var.d1).p() || r44Var.V0) ? this.x.g ? z2 || r44Var.q1.contains(Long.valueOf(f34Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
        if ((b == 0) != (this.F == 0)) {
            requestLayout();
        }
        this.F = b;
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.G = null;
        }
        boolean z3 = b == 1;
        tp8 tp8Var = this.r;
        tp8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        tra traVar = this.d;
        n79 n79Var = this.c;
        if (!z) {
            n79Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            n79Var.setTranslationX(b == 1 ? 0.0f : -ol.M(16.0f));
            traVar.setTranslationX(b == 1 ? ol.M(16.0f) : 0.0f);
            tp8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            tp8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            tp8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            tp8Var.setVisibility(b == 1 ? 0 : 8);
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
        this.G = animatorSet2;
        if (b == 1) {
            f = 0.0f;
            c = 0;
        } else {
            c = 0;
            f = -ol.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? ol.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(traVar, (Property<tra, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(tp8Var, (Property<tp8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(tp8Var, (Property<tp8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(tp8Var, (Property<tp8, Float>) property4, fArr6);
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
        this.G.addListener(new tz1(this, b, (byte) 1));
        this.G.setDuration(250L);
        this.G.setInterpolator(new OvershootInterpolator(1.02f));
        this.G.start();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        r44 r44Var = this.H;
        int i3 = r44Var.d1;
        if (i == ds7.B0) {
            if (this.s != null && (p02 = gw6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = r44Var.Z1;
                if (eVar == null) {
                    eVar = new ov0(this, (byte) 5);
                }
                o04.z0(eVar, p02, true, null, new xx3(this, (byte) 8));
                this.s = null;
            }
            if (this.w == null || (p0 = gw6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = r44Var.Z1;
            if (eVar2 == null) {
                eVar2 = new ov0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            c24 c24Var = new c24(this, p0, (byte) 2);
            Pattern pattern = o04.L1;
            if (eVar3.getFragmentView() != null) {
                gw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, c24Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.H.d1).n(this, ds7.B0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.x(wtb.d7));
            }
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, this.E);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ol.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        tra traVar = this.d;
        traVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(ol.M(4.0f) + traVar.getTextWidth());
            float M2 = ol.M(4.0f) + (traVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = ol.M(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // otb
    public final void updateColors() {
        r44 r44Var = this.H;
        try {
            int x = r44Var.x(wtb.Fi);
            int x2 = r44Var.x(wtb.Hi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    wtb.F1(textView.getBackground(), x, false);
                    wtb.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    wtb.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
