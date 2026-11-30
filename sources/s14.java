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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s14 extends FrameLayout implements qrb, hq7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ a34 H;
    public int a;
    public int b;
    public final s59 c;
    public final xpa d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final zn8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public o14 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s14(a34 a34Var, Context context) {
        super(context);
        this.H = a34Var;
        usb usbVar = vsb.a;
        s59 s59Var = new s59(context);
        this.c = s59Var;
        s59Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = xrb.Lf;
        trb trbVar = a34Var.a2;
        vsb.s(s59Var, i, trbVar, PorterDuff.Mode.SRC_ATOP);
        addView(s59Var, rwe.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.d = xpaVar;
        xpaVar.setTextSize(15);
        vsb.W(xpaVar, i, trbVar);
        xpaVar.setTypeface(hl.o());
        xpaVar.setOnClickListener(new r14(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        vsb.X(textView, i, trbVar);
        textView.setTypeface(hl.o());
        int M = hl.M(8.0f);
        int i2 = xrb.Ef;
        ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.12f, a34Var.x(i2)));
        rsb K = vsb.K(0.12f, i2);
        textView.setBackground(b0);
        vsb.j(textView, b0, K, null, trbVar);
        textView.setPadding(hl.M(6.0f), hl.M(1.5f), hl.M(6.0f), hl.M(1.5f));
        textView.setText(xd6.M0(2131749190, null));
        xpaVar.setEllipsizeByGradient(true);
        addView(xpaVar, rwe.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, rwe.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(hl.M(11.0f), hl.M(11.0f), hl.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new r14(this, (byte) 1));
        addView(frameLayout, rwe.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setText(xd6.M0(2131754479, null));
        vsb.X(textView2, xrb.Ji, trbVar);
        int i3 = xrb.Fi;
        textView2.setBackground(prb.d(a34Var.x(i3), a34Var.x(xrb.Hi), 16.0f));
        textView2.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new r14(this, (byte) 2));
        frameLayout.addView(textView2, rwe.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hl.o());
        textView3.setText(xd6.M0(2131744504, null));
        vsb.X(textView3, xrb.Ii, trbVar);
        textView3.setBackground(prb.d(0, a34Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(hl.M(4.0f));
        textView3.setOnClickListener(new r14(this, (byte) 3));
        frameLayout.addView(textView3, rwe.h(-2.0f, 26.0f, 8388661));
        zn8 zn8Var = new zn8(hl.M(16.0f), trbVar, context, false);
        this.r = zn8Var;
        zn8Var.setIcon(R.raw.unlock_icon);
        zn8Var.b(xd6.M0(2131743523, null), new r14(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zn8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = hl.M(1.0f);
            marginLayoutParams.topMargin = hl.M(1.0f);
            int M2 = hl.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) zn8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = hl.M(5.0f);
            marginLayoutParams2.topMargin = hl.M(-0.5f);
            zn8Var.getChildAt(0).setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, rwe.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        o14 o14Var = this.x;
        if (o14Var == null) {
            return;
        }
        boolean z2 = o14Var.f;
        a34 a34Var = this.H;
        byte b = (this.x.e || wec.h(a34Var.d1).p() || a34Var.V0) ? this.x.g ? z2 || a34Var.q1.contains(Long.valueOf(o14Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        zn8 zn8Var = this.r;
        zn8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        xpa xpaVar = this.d;
        s59 s59Var = this.c;
        if (!z) {
            s59Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            s59Var.setTranslationX(b == 1 ? 0.0f : -hl.M(16.0f));
            xpaVar.setTranslationX(b == 1 ? hl.M(16.0f) : 0.0f);
            zn8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            zn8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            zn8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            zn8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -hl.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? hl.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(zn8Var, (Property<zn8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(zn8Var, (Property<zn8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(zn8Var, (Property<zn8, Float>) property4, fArr6);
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
        this.G.addListener(new uy1(this, b, (byte) 1));
        this.G.setDuration(250L);
        this.G.setInterpolator(new OvershootInterpolator(1.02f));
        this.G.start();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        a34 a34Var = this.H;
        int i3 = a34Var.d1;
        if (i == lq7.B0) {
            if (this.s != null && (p02 = qu6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = a34Var.Z1;
                if (eVar == null) {
                    eVar = new qu0(this, (byte) 5);
                }
                xy3.F0(eVar, p02, true, null, new xw3(this, (byte) 6));
                this.s = null;
            }
            if (this.w == null || (p0 = qu6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = a34Var.Z1;
            if (eVar2 == null) {
                eVar2 = new qu0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            hy3 hy3Var = new hy3(this, p0, (byte) 3);
            Pattern pattern = xy3.P1;
            if (eVar3.getFragmentView() != null) {
                qu6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, hy3Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.H.d1).n(this, lq7.B0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.x(xrb.d7));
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
        int M = hl.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        xpa xpaVar = this.d;
        xpaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(hl.M(4.0f) + xpaVar.getTextWidth());
            float M2 = hl.M(4.0f) + (xpaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = hl.M(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        a34 a34Var = this.H;
        try {
            int x = a34Var.x(xrb.Fi);
            int x2 = a34Var.x(xrb.Hi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    xrb.F1(textView.getBackground(), x, false);
                    xrb.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    xrb.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
