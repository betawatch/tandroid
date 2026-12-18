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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a74 extends FrameLayout implements c6c, r18 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final /* synthetic */ i84 K;
    public int a;
    public int b;
    public final ei9 c;
    public final t3b d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final d09 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public w64 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a74(i84 i84Var, Context context) {
        super(context);
        this.K = i84Var;
        l7c l7cVar = m7c.a;
        ei9 ei9Var = new ei9(context);
        this.c = ei9Var;
        ei9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = j6c.Ff;
        f6c f6cVar = i84Var.d2;
        m7c.s(ei9Var, i, f6cVar, PorterDuff.Mode.SRC_ATOP);
        addView(ei9Var, zdf.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        t3bVar.setTextSize(15);
        m7c.W(t3bVar, i, f6cVar);
        t3bVar.setTypeface(cm.o());
        t3bVar.setOnClickListener(new z64(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        m7c.X(textView, i, f6cVar);
        textView.setTypeface(cm.o());
        int M = cm.M(8.0f);
        int i2 = j6c.yf;
        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.12f, i84Var.x(i2)));
        i7c K = m7c.K(0.12f, i2);
        textView.setBackground(Y);
        m7c.j(textView, Y, K, null, f6cVar);
        textView.setPadding(cm.M(6.0f), cm.M(1.5f), cm.M(6.0f), cm.M(1.5f));
        textView.setText(on6.M0(2131749129, null));
        t3bVar.setEllipsizeByGradient(true);
        addView(t3bVar, zdf.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, zdf.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(cm.M(11.0f), cm.M(11.0f), cm.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new z64(this, (byte) 1));
        addView(frameLayout, zdf.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131754479, null));
        m7c.X(textView2, j6c.Bi, f6cVar);
        int i3 = j6c.xi;
        textView2.setBackground(b6c.d(i84Var.x(i3), i84Var.x(j6c.zi), 16.0f));
        textView2.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new z64(this, (byte) 2));
        frameLayout.addView(textView2, zdf.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cm.o());
        textView3.setText(on6.M0(2131744379, null));
        m7c.X(textView3, j6c.Ai, f6cVar);
        textView3.setBackground(b6c.d(0, i84Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(cm.M(4.0f));
        textView3.setOnClickListener(new z64(this, (byte) 3));
        frameLayout.addView(textView3, zdf.h(-2.0f, 26.0f, 8388661));
        d09 d09Var = new d09(cm.M(16.0f), f6cVar, context, false);
        this.r = d09Var;
        d09Var.setIcon(R.raw.unlock_icon);
        d09Var.b(on6.M0(2131743398, null), new z64(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = cm.M(1.0f);
            marginLayoutParams.topMargin = cm.M(1.0f);
            int M2 = cm.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) d09Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = cm.M(5.0f);
            marginLayoutParams2.topMargin = cm.M(-0.5f);
            d09Var.getChildAt(0).setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, zdf.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        w64 w64Var = this.x;
        if (w64Var == null) {
            return;
        }
        boolean z2 = w64Var.f;
        i84 i84Var = this.K;
        byte b = (this.x.e || ztc.h(i84Var.g1).p() || i84Var.Y0) ? this.x.g ? z2 || i84Var.t1.contains(Long.valueOf(w64Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        d09 d09Var = this.r;
        d09Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        t3b t3bVar = this.d;
        ei9 ei9Var = this.c;
        if (!z) {
            ei9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            ei9Var.setTranslationX(b == 1 ? 0.0f : -cm.M(16.0f));
            t3bVar.setTranslationX(b == 1 ? cm.M(16.0f) : 0.0f);
            d09Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            d09Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            d09Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            d09Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -cm.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? cm.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(d09Var, (Property<d09, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(d09Var, (Property<d09, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(d09Var, (Property<d09, Float>) property4, fArr6);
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
        this.J.addListener(new ry1(this, b, (byte) 1));
        this.J.setDuration(250L);
        this.J.setInterpolator(new OvershootInterpolator(1.02f));
        this.J.start();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        i84 i84Var = this.K;
        int i3 = i84Var.g1;
        if (i == v18.D0) {
            if (this.s != null && (p02 = l47.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = i84Var.c2;
                if (eVar == null) {
                    eVar = new nw0(this, (byte) 5);
                }
                h44.y0(eVar, p02, true, null, new b24(this, (byte) 7));
                this.s = null;
            }
            if (this.w == null || (p0 = l47.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = i84Var.c2;
            if (eVar2 == null) {
                eVar2 = new nw0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            s34 s34Var = new s34(this, p0, (byte) 3);
            Pattern pattern = h44.O1;
            if (eVar3.getFragmentView() != null) {
                l47.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, s34Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.K.g1).n(this, v18.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.x(j6c.X6));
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
        int M = cm.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        t3b t3bVar = this.d;
        t3bVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(cm.M(4.0f) + t3bVar.getTextWidth());
            float M2 = cm.M(4.0f) + (t3bVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = cm.M(this.I == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.I == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        i84 i84Var = this.K;
        try {
            int x = i84Var.x(j6c.xi);
            int x2 = i84Var.x(j6c.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    j6c.F1(textView.getBackground(), x, false);
                    j6c.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    j6c.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
