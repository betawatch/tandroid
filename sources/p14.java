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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p14 extends FrameLayout implements hqb, ap7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ x24 H;
    public int a;
    public int b;
    public final m49 c;
    public final qoa d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final rm8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public l14 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p14(x24 x24Var, Context context) {
        super(context);
        this.H = x24Var;
        mrb mrbVar = nrb.a;
        m49 m49Var = new m49(context);
        this.c = m49Var;
        m49Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = pqb.Lf;
        kqb kqbVar = x24Var.a2;
        nrb.s(m49Var, i, kqbVar, PorterDuff.Mode.SRC_ATOP);
        addView(m49Var, que.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.d = qoaVar;
        qoaVar.setTextSize(15);
        nrb.W(qoaVar, i, kqbVar);
        qoaVar.setTypeface(gl.o());
        qoaVar.setOnClickListener(new o14(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        nrb.X(textView, i, kqbVar);
        textView.setTypeface(gl.o());
        int M = gl.M(8.0f);
        int i2 = pqb.Ef;
        ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.12f, x24Var.y(i2)));
        jrb K = nrb.K(0.12f, i2);
        textView.setBackground(b0);
        nrb.j(textView, b0, K, null, kqbVar);
        textView.setPadding(gl.M(6.0f), gl.M(1.5f), gl.M(6.0f), gl.M(1.5f));
        textView.setText(sc6.M0(2131749190, null));
        qoaVar.setEllipsizeByGradient(true);
        addView(qoaVar, que.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, que.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(gl.M(11.0f), gl.M(11.0f), gl.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new o14(this, (byte) 1));
        addView(frameLayout, que.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(sc6.M0(2131754479, null));
        nrb.X(textView2, pqb.Ji, kqbVar);
        int i3 = pqb.Fi;
        textView2.setBackground(gqb.d(x24Var.y(i3), x24Var.y(pqb.Hi), 16.0f));
        textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new o14(this, (byte) 2));
        frameLayout.addView(textView2, que.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setText(sc6.M0(2131744504, null));
        nrb.X(textView3, pqb.Ii, kqbVar);
        textView3.setBackground(gqb.d(0, x24Var.y(i3) & 452984831, 16.0f));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(gl.M(4.0f));
        textView3.setOnClickListener(new o14(this, (byte) 3));
        frameLayout.addView(textView3, que.h(-2.0f, 26.0f, 8388661));
        rm8 rm8Var = new rm8(gl.M(16.0f), kqbVar, context, false);
        this.r = rm8Var;
        rm8Var.setIcon(R.raw.unlock_icon);
        rm8Var.b(sc6.M0(2131743523, null), new o14(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rm8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = gl.M(1.0f);
            marginLayoutParams.topMargin = gl.M(1.0f);
            int M2 = gl.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) rm8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = gl.M(5.0f);
            marginLayoutParams2.topMargin = gl.M(-0.5f);
            rm8Var.getChildAt(0).setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, que.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        l14 l14Var = this.x;
        if (l14Var == null) {
            return;
        }
        boolean z2 = l14Var.f;
        x24 x24Var = this.H;
        byte b = (this.x.e || pdc.h(x24Var.d1).p() || x24Var.V0) ? this.x.g ? z2 || x24Var.q1.contains(Long.valueOf(l14Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        rm8 rm8Var = this.r;
        rm8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        qoa qoaVar = this.d;
        m49 m49Var = this.c;
        if (!z) {
            m49Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            m49Var.setTranslationX(b == 1 ? 0.0f : -gl.M(16.0f));
            qoaVar.setTranslationX(b == 1 ? gl.M(16.0f) : 0.0f);
            rm8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            rm8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            rm8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            rm8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -gl.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? gl.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rm8Var, (Property<rm8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(rm8Var, (Property<rm8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(rm8Var, (Property<rm8, Float>) property4, fArr6);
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

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        x24 x24Var = this.H;
        int i3 = x24Var.d1;
        if (i == ep7.B0) {
            if (this.s != null && (p02 = ot6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = x24Var.Z1;
                if (eVar == null) {
                    eVar = new qu0(this, (byte) 5);
                }
                uy3.F0(eVar, p02, true, null, new uw3(this, (byte) 6));
                this.s = null;
            }
            if (this.w == null || (p0 = ot6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = x24Var.Z1;
            if (eVar2 == null) {
                eVar2 = new qu0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            ey3 ey3Var = new ey3(this, p0, (byte) 3);
            Pattern pattern = uy3.P1;
            if (eVar3.getFragmentView() != null) {
                ot6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, ey3Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.H.d1).n(this, ep7.B0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.y(pqb.d7));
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
        int M = gl.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        qoa qoaVar = this.d;
        qoaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(gl.M(4.0f) + qoaVar.getTextWidth());
            float M2 = gl.M(4.0f) + (qoaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = gl.M(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        x24 x24Var = this.H;
        try {
            int y = x24Var.y(pqb.Fi);
            int y2 = x24Var.y(pqb.Hi);
            if (y != this.a || y2 != this.b) {
                this.a = y;
                this.b = y2;
                TextView textView = this.h;
                if (textView != null) {
                    pqb.F1(textView.getBackground(), y, false);
                    pqb.F1(textView.getBackground(), y2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    pqb.F1(textView2.getBackground(), y & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
