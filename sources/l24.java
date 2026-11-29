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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l24 extends FrameLayout implements tqb, kp7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ t34 H;
    public int a;
    public int b;
    public final t49 c;
    public final yoa d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final an8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public h24 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l24(t34 t34Var, Context context) {
        super(context);
        this.H = t34Var;
        zrb zrbVar = asb.a;
        t49 t49Var = new t49(context);
        this.c = t49Var;
        t49Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = brb.Lf;
        wqb wqbVar = t34Var.a2;
        asb.s(t49Var, i, wqbVar, PorterDuff.Mode.SRC_ATOP);
        addView(t49Var, dve.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        yoaVar.setTextSize(15);
        asb.W(yoaVar, i, wqbVar);
        yoaVar.setTypeface(hm.o());
        yoaVar.setOnClickListener(new k24(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        asb.X(textView, i, wqbVar);
        textView.setTypeface(hm.o());
        int L = hm.L(8.0f);
        int i2 = brb.Ef;
        ShapeDrawable b0 = brb.b0(L, brb.p1(0.12f, t34Var.x(i2)));
        wrb K = asb.K(0.12f, i2);
        textView.setBackground(b0);
        asb.j(textView, b0, K, null, wqbVar);
        textView.setPadding(hm.L(6.0f), hm.L(1.5f), hm.L(6.0f), hm.L(1.5f));
        textView.setText(nd6.M0(2131749166, null));
        yoaVar.setEllipsizeByGradient(true);
        addView(yoaVar, dve.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, dve.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(hm.L(11.0f), hm.L(11.0f), hm.L(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new k24(this, (byte) 1));
        addView(frameLayout, dve.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setText(nd6.M0(2131754479, null));
        asb.X(textView2, brb.Ji, wqbVar);
        int i3 = brb.Fi;
        textView2.setBackground(sqb.d(t34Var.x(i3), t34Var.x(brb.Hi), 16.0f));
        textView2.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new k24(this, (byte) 2));
        frameLayout.addView(textView2, dve.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hm.o());
        textView3.setText(nd6.M0(2131744480, null));
        asb.X(textView3, brb.Ii, wqbVar);
        textView3.setBackground(sqb.d(0, t34Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(hm.L(4.0f));
        textView3.setOnClickListener(new k24(this, (byte) 3));
        frameLayout.addView(textView3, dve.h(-2.0f, 26.0f, 8388661));
        an8 an8Var = new an8(hm.L(16.0f), wqbVar, context, false);
        this.r = an8Var;
        an8Var.setIcon(R.raw.unlock_icon);
        an8Var.b(nd6.M0(2131743499, null), new k24(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) an8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = hm.L(1.0f);
            marginLayoutParams.topMargin = hm.L(1.0f);
            int L2 = hm.L(20.0f);
            marginLayoutParams.height = L2;
            marginLayoutParams.width = L2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) an8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = hm.L(5.0f);
            marginLayoutParams2.topMargin = hm.L(-0.5f);
            an8Var.getChildAt(0).setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, dve.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        h24 h24Var = this.x;
        if (h24Var == null) {
            return;
        }
        boolean z2 = h24Var.f;
        t34 t34Var = this.H;
        byte b = (this.x.e || aec.h(t34Var.d1).p() || t34Var.V0) ? this.x.g ? z2 || t34Var.q1.contains(Long.valueOf(h24Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        an8 an8Var = this.r;
        an8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        yoa yoaVar = this.d;
        t49 t49Var = this.c;
        if (!z) {
            t49Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            t49Var.setTranslationX(b == 1 ? 0.0f : -hm.L(16.0f));
            yoaVar.setTranslationX(b == 1 ? hm.L(16.0f) : 0.0f);
            an8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            an8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            an8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            an8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -hm.L(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? hm.L(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(an8Var, (Property<an8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(an8Var, (Property<an8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(an8Var, (Property<an8, Float>) property4, fArr6);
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
        this.G.addListener(new rz1(this, b, (byte) 1));
        this.G.setDuration(250L);
        this.G.setInterpolator(new OvershootInterpolator(1.02f));
        this.G.start();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        t34 t34Var = this.H;
        int i3 = t34Var.d1;
        if (i == op7.B0) {
            if (this.s != null && (p02 = iu6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = t34Var.Z1;
                if (eVar == null) {
                    eVar = new qv0(this, (byte) 5);
                }
                qz3.F0(eVar, p02, true, null, new zw3(this, (byte) 8));
                this.s = null;
            }
            if (this.w == null || (p0 = iu6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = t34Var.Z1;
            if (eVar2 == null) {
                eVar2 = new qv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            lx3 lx3Var = new lx3(this, p0, (byte) 4);
            Pattern pattern = qz3.P1;
            if (eVar3.getFragmentView() != null) {
                iu6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, lx3Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.H.d1).n(this, op7.B0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.x(brb.d7));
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
        int L = hm.L(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = L + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        yoa yoaVar = this.d;
        yoaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(hm.L(4.0f) + yoaVar.getTextWidth());
            float L2 = hm.L(4.0f) + (yoaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > L2) {
                textView.setTranslationX(L2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = hm.L(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        t34 t34Var = this.H;
        try {
            int x = t34Var.x(brb.Fi);
            int x2 = t34Var.x(brb.Hi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    brb.F1(textView.getBackground(), x, false);
                    brb.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    brb.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
