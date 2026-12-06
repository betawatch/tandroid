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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o34 extends FrameLayout implements kvb, ut7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ w44 H;
    public int a;
    public int b;
    public final g99 c;
    public final tta d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final kr8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public k34 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o34(w44 w44Var, Context context) {
        super(context);
        this.H = w44Var;
        pwb pwbVar = qwb.a;
        g99 g99Var = new g99(context);
        this.c = g99Var;
        g99Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = svb.Lf;
        nvb nvbVar = w44Var.a2;
        qwb.s(g99Var, i, nvbVar, PorterDuff.Mode.SRC_ATOP);
        addView(g99Var, n0f.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        ttaVar.setTextSize(15);
        qwb.W(ttaVar, i, nvbVar);
        ttaVar.setTypeface(ul.o());
        ttaVar.setOnClickListener(new n34(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        qwb.X(textView, i, nvbVar);
        textView.setTypeface(ul.o());
        int M = ul.M(8.0f);
        int i2 = svb.Ef;
        ShapeDrawable b0 = svb.b0(M, svb.r1(0.12f, w44Var.y(i2)));
        mwb K = qwb.K(0.12f, i2);
        textView.setBackground(b0);
        qwb.j(textView, b0, K, null, nvbVar);
        textView.setPadding(ul.M(6.0f), ul.M(1.5f), ul.M(6.0f), ul.M(1.5f));
        textView.setText(fg6.M0(2131749191, null));
        ttaVar.setEllipsizeByGradient(true);
        addView(ttaVar, n0f.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, n0f.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(ul.M(11.0f), ul.M(11.0f), ul.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new n34(this, (byte) 1));
        addView(frameLayout, n0f.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setText(fg6.M0(2131754479, null));
        qwb.X(textView2, svb.Hi, nvbVar);
        int i3 = svb.Di;
        textView2.setBackground(jvb.d(w44Var.y(i3), w44Var.y(svb.Fi), 16.0f));
        textView2.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new n34(this, (byte) 2));
        frameLayout.addView(textView2, n0f.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ul.o());
        textView3.setText(fg6.M0(2131744454, null));
        qwb.X(textView3, svb.Gi, nvbVar);
        textView3.setBackground(jvb.d(0, w44Var.y(i3) & 452984831, 16.0f));
        textView3.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(ul.M(4.0f));
        textView3.setOnClickListener(new n34(this, (byte) 3));
        frameLayout.addView(textView3, n0f.h(-2.0f, 26.0f, 8388661));
        kr8 kr8Var = new kr8(ul.M(16.0f), nvbVar, context, false);
        this.r = kr8Var;
        kr8Var.setIcon(R.raw.unlock_icon);
        kr8Var.b(fg6.M0(2131743473, null), new n34(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kr8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = ul.M(1.0f);
            marginLayoutParams.topMargin = ul.M(1.0f);
            int M2 = ul.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) kr8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = ul.M(5.0f);
            marginLayoutParams2.topMargin = ul.M(-0.5f);
            kr8Var.getChildAt(0).setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, n0f.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        k34 k34Var = this.x;
        if (k34Var == null) {
            return;
        }
        boolean z2 = k34Var.f;
        w44 w44Var = this.H;
        byte b = (this.x.e || uic.h(w44Var.d1).p() || w44Var.V0) ? this.x.g ? z2 || w44Var.q1.contains(Long.valueOf(k34Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        kr8 kr8Var = this.r;
        kr8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        tta ttaVar = this.d;
        g99 g99Var = this.c;
        if (!z) {
            g99Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            g99Var.setTranslationX(b == 1 ? 0.0f : -ul.M(16.0f));
            ttaVar.setTranslationX(b == 1 ? ul.M(16.0f) : 0.0f);
            kr8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            kr8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            kr8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            kr8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -ul.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? ul.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(kr8Var, (Property<kr8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(kr8Var, (Property<kr8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(kr8Var, (Property<kr8, Float>) property4, fArr6);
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
        this.G.addListener(new yz1(this, b, (byte) 1));
        this.G.setDuration(250L);
        this.G.setInterpolator(new OvershootInterpolator(1.02f));
        this.G.start();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        w44 w44Var = this.H;
        int i3 = w44Var.d1;
        if (i == yt7.D0) {
            if (this.s != null && (p02 = yw6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = w44Var.Z1;
                if (eVar == null) {
                    eVar = new uv0(this, (byte) 5);
                }
                t04.z0(eVar, p02, true, null, new dy3(this, (byte) 8));
                this.s = null;
            }
            if (this.w == null || (p0 = yw6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = w44Var.Z1;
            if (eVar2 == null) {
                eVar2 = new uv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            h24 h24Var = new h24(this, p0, (byte) 2);
            Pattern pattern = t04.L1;
            if (eVar3.getFragmentView() != null) {
                yw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, h24Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.H.d1).n(this, yt7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.y(svb.d7));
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
        int M = ul.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        tta ttaVar = this.d;
        ttaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(ul.M(4.0f) + ttaVar.getTextWidth());
            float M2 = ul.M(4.0f) + (ttaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = ul.M(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        w44 w44Var = this.H;
        try {
            int y = w44Var.y(svb.Di);
            int y2 = w44Var.y(svb.Fi);
            if (y != this.a || y2 != this.b) {
                this.a = y;
                this.b = y2;
                TextView textView = this.h;
                if (textView != null) {
                    svb.H1(textView.getBackground(), y, false);
                    svb.H1(textView.getBackground(), y2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    svb.H1(textView2.getBackground(), y & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
