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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j34 extends FrameLayout implements ptb, as7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ r44 H;
    public int a;
    public int b;
    public final o79 c;
    public final ura d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final up8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public f34 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j34(r44 r44Var, Context context) {
        super(context);
        this.H = r44Var;
        uub uubVar = vub.a;
        o79 o79Var = new o79(context);
        this.c = o79Var;
        o79Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = xtb.Lf;
        stb stbVar = r44Var.a2;
        vub.s(o79Var, i, stbVar, PorterDuff.Mode.SRC_ATOP);
        addView(o79Var, tye.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        ura uraVar = new ura(context);
        this.d = uraVar;
        uraVar.setTextSize(15);
        vub.W(uraVar, i, stbVar);
        uraVar.setTypeface(ol.o());
        uraVar.setOnClickListener(new i34(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        vub.X(textView, i, stbVar);
        textView.setTypeface(ol.o());
        int M = ol.M(8.0f);
        int i2 = xtb.Ef;
        ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.12f, r44Var.x(i2)));
        rub K = vub.K(0.12f, i2);
        textView.setBackground(b0);
        vub.j(textView, b0, K, null, stbVar);
        textView.setPadding(ol.M(6.0f), ol.M(1.5f), ol.M(6.0f), ol.M(1.5f));
        textView.setText(pf6.M0(2131749190, null));
        uraVar.setEllipsizeByGradient(true);
        addView(uraVar, tye.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, tye.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(ol.M(11.0f), ol.M(11.0f), ol.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new i34(this, (byte) 1));
        addView(frameLayout, tye.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(pf6.M0(2131754479, null));
        vub.X(textView2, xtb.Ji, stbVar);
        int i3 = xtb.Fi;
        textView2.setBackground(otb.d(r44Var.x(i3), r44Var.x(xtb.Hi), 16.0f));
        textView2.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new i34(this, (byte) 2));
        frameLayout.addView(textView2, tye.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ol.o());
        textView3.setText(pf6.M0(2131744498, null));
        vub.X(textView3, xtb.Ii, stbVar);
        textView3.setBackground(otb.d(0, r44Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(ol.M(4.0f));
        textView3.setOnClickListener(new i34(this, (byte) 3));
        frameLayout.addView(textView3, tye.h(-2.0f, 26.0f, 8388661));
        up8 up8Var = new up8(ol.M(16.0f), stbVar, context, false);
        this.r = up8Var;
        up8Var.setIcon(R.raw.unlock_icon);
        up8Var.b(pf6.M0(2131743517, null), new i34(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) up8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = ol.M(1.0f);
            marginLayoutParams.topMargin = ol.M(1.0f);
            int M2 = ol.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) up8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = ol.M(5.0f);
            marginLayoutParams2.topMargin = ol.M(-0.5f);
            up8Var.getChildAt(0).setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, tye.h(-2.0f, 26.0f, 8388661));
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
        byte b = (this.x.e || ygc.h(r44Var.d1).p() || r44Var.V0) ? this.x.g ? z2 || r44Var.q1.contains(Long.valueOf(f34Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        up8 up8Var = this.r;
        up8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        ura uraVar = this.d;
        o79 o79Var = this.c;
        if (!z) {
            o79Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            o79Var.setTranslationX(b == 1 ? 0.0f : -ol.M(16.0f));
            uraVar.setTranslationX(b == 1 ? ol.M(16.0f) : 0.0f);
            up8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            up8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            up8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            up8Var.setVisibility(b == 1 ? 0 : 8);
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
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? ol.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(up8Var, (Property<up8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(up8Var, (Property<up8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(up8Var, (Property<up8, Float>) property4, fArr6);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        r44 r44Var = this.H;
        int i3 = r44Var.d1;
        if (i == es7.B0) {
            if (this.s != null && (p02 = hw6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = r44Var.Z1;
                if (eVar == null) {
                    eVar = new ov0(this, (byte) 5);
                }
                o04.z0(eVar, p02, true, null, new xx3(this, (byte) 8));
                this.s = null;
            }
            if (this.w == null || (p0 = hw6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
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
                hw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, c24Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.H.d1).n(this, es7.B0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.x(xtb.d7));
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
        ura uraVar = this.d;
        uraVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(ol.M(4.0f) + uraVar.getTextWidth());
            float M2 = ol.M(4.0f) + (uraVar.getMaxTextWidth() - measuredWidth);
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

    @Override // ptb
    public final void updateColors() {
        r44 r44Var = this.H;
        try {
            int x = r44Var.x(xtb.Fi);
            int x2 = r44Var.x(xtb.Hi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    xtb.F1(textView.getBackground(), x, false);
                    xtb.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    xtb.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
