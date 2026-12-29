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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n44 extends FrameLayout implements rle, ax7 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final /* synthetic */ u54 K;
    public int a;
    public int b;
    public final lc9 c;
    public final bwa d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final uu8 r;
    public wac s;
    public wac w;
    public j44 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n44(u54 u54Var, Context context) {
        super(context);
        this.K = u54Var;
        zme zmeVar = ane.a;
        lc9 lc9Var = new lc9(context);
        this.c = lc9Var;
        lc9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = yle.Ff;
        ule uleVar = u54Var.d2;
        ane.s(lc9Var, i, uleVar, PorterDuff.Mode.SRC_ATOP);
        addView(lc9Var, euh.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        bwaVar.setTextSize(15);
        ane.W(bwaVar, i, uleVar);
        bwaVar.setTypeface(nm.o());
        bwaVar.setOnClickListener(new m44(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        ane.X(textView, i, uleVar);
        textView.setTypeface(nm.o());
        int M = nm.M(8.0f);
        int i2 = yle.yf;
        ShapeDrawable Z = yle.Z(M, yle.q1(0.12f, u54Var.x(i2)));
        wme K = ane.K(0.12f, i2);
        textView.setBackground(Z);
        ane.j(textView, Z, K, null, uleVar);
        textView.setPadding(nm.M(6.0f), nm.M(1.5f), nm.M(6.0f), nm.M(1.5f));
        textView.setText(fj6.M0(2131749086, null));
        bwaVar.setEllipsizeByGradient(true);
        addView(bwaVar, euh.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, euh.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new m44(this, (byte) 1));
        addView(frameLayout, euh.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setText(fj6.M0(2131754479, null));
        ane.X(textView2, yle.Bi, uleVar);
        int i3 = yle.xi;
        textView2.setBackground(qle.d(u54Var.x(i3), u54Var.x(yle.zi), 16.0f));
        textView2.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new m44(this, (byte) 2));
        frameLayout.addView(textView2, euh.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.o());
        textView3.setText(fj6.M0(2131744275, null));
        ane.X(textView3, yle.Ai, uleVar);
        textView3.setBackground(qle.d(0, u54Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(nm.M(4.0f));
        textView3.setOnClickListener(new m44(this, (byte) 3));
        frameLayout.addView(textView3, euh.h(-2.0f, 26.0f, 8388661));
        uu8 uu8Var = new uu8(nm.M(16.0f), uleVar, context, false);
        this.r = uu8Var;
        uu8Var.setIcon(R.raw.unlock_icon);
        uu8Var.b(fj6.M0(2131743291, null), new m44(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uu8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = nm.M(1.0f);
            marginLayoutParams.topMargin = nm.M(1.0f);
            int M2 = nm.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) uu8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = nm.M(5.0f);
            marginLayoutParams2.topMargin = nm.M(-0.5f);
            uu8Var.getChildAt(0).setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, euh.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        j44 j44Var = this.x;
        if (j44Var == null) {
            return;
        }
        boolean z2 = j44Var.f;
        u54 u54Var = this.K;
        byte b = (this.x.e || t9f.h(u54Var.g1).p() || u54Var.Y0) ? this.x.g ? z2 || u54Var.t1.contains(Long.valueOf(j44Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        uu8 uu8Var = this.r;
        uu8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        bwa bwaVar = this.d;
        lc9 lc9Var = this.c;
        if (!z) {
            lc9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            lc9Var.setTranslationX(b == 1 ? 0.0f : -nm.M(16.0f));
            bwaVar.setTranslationX(b == 1 ? nm.M(16.0f) : 0.0f);
            uu8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            uu8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            uu8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            uu8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -nm.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? nm.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(uu8Var, (Property<uu8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(uu8Var, (Property<uu8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(uu8Var, (Property<uu8, Float>) property4, fArr6);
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
        this.J.addListener(new px1(this, b, (byte) 1));
        this.J.setDuration(250L);
        this.J.setInterpolator(new OvershootInterpolator(1.02f));
        this.J.start();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet q0;
        TLRPC.TL_messages_stickerSet q02;
        u54 u54Var = this.K;
        int i3 = u54Var.g1;
        if (i == ex7.D0) {
            if (this.s != null && (q02 = zz6.e0(i3).q0(this.s.id)) != null && q02.set != null) {
                e eVar = u54Var.c2;
                if (eVar == null) {
                    eVar = new hw0(this, (byte) 5);
                }
                f24.A0(eVar, q02, true, null, new xy3(this, (byte) 12));
                this.s = null;
            }
            if (this.w == null || (q0 = zz6.e0(i3).q0(this.w.id)) == null || q0.set == null) {
                return;
            }
            e eVar2 = u54Var.c2;
            if (eVar2 == null) {
                eVar2 = new hw0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            c04 c04Var = new c04(this, q0, (byte) 4);
            Pattern pattern = f24.O1;
            if (eVar3.getFragmentView() != null) {
                zz6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), q0, null, 0, eVar3, null, true, true, c04Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.K.g1).n(this, ex7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.x(yle.X6));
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
        int M = nm.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        bwa bwaVar = this.d;
        bwaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(nm.M(4.0f) + bwaVar.getTextWidth());
            float M2 = nm.M(4.0f) + (bwaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = nm.M(this.I == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.I == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // rle
    public final void updateColors() {
        u54 u54Var = this.K;
        try {
            int x = u54Var.x(yle.xi);
            int x2 = u54Var.x(yle.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    yle.G1(textView.getBackground(), x, false);
                    yle.G1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    yle.G1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
