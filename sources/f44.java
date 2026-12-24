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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f44 extends FrameLayout implements h0c, tw7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ n54 H;
    public int a;
    public int b;
    public final fd9 c;
    public final xxa d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final cv8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public b44 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f44(n54 n54Var, Context context) {
        super(context);
        this.H = n54Var;
        q1c q1cVar = r1c.a;
        fd9 fd9Var = new fd9(context);
        this.c = fd9Var;
        fd9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = p0c.Ff;
        k0c k0cVar = n54Var.a2;
        r1c.s(fd9Var, i, k0cVar, PorterDuff.Mode.SRC_ATOP);
        addView(fd9Var, o6f.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        xxaVar.setTextSize(15);
        r1c.W(xxaVar, i, k0cVar);
        xxaVar.setTypeface(bm.o());
        xxaVar.setOnClickListener(new e44(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        r1c.X(textView, i, k0cVar);
        textView.setTypeface(bm.o());
        int M = bm.M(8.0f);
        int i2 = p0c.yf;
        ShapeDrawable Z = p0c.Z(M, p0c.p1(0.12f, n54Var.x(i2)));
        n1c K = r1c.K(0.12f, i2);
        textView.setBackground(Z);
        r1c.j(textView, Z, K, null, k0cVar);
        textView.setPadding(bm.M(6.0f), bm.M(1.5f), bm.M(6.0f), bm.M(1.5f));
        textView.setText(wi6.M0(2131749116, null));
        xxaVar.setEllipsizeByGradient(true);
        addView(xxaVar, o6f.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, o6f.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new e44(this, (byte) 1));
        addView(frameLayout, o6f.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(wi6.M0(2131754479, null));
        r1c.X(textView2, p0c.Bi, k0cVar);
        int i3 = p0c.xi;
        textView2.setBackground(g0c.d(n54Var.x(i3), n54Var.x(p0c.zi), 16.0f));
        textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new e44(this, (byte) 2));
        frameLayout.addView(textView2, o6f.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(wi6.M0(2131744336, null));
        r1c.X(textView3, p0c.Ai, k0cVar);
        textView3.setBackground(g0c.d(0, n54Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(bm.M(4.0f));
        textView3.setOnClickListener(new e44(this, (byte) 3));
        frameLayout.addView(textView3, o6f.h(-2.0f, 26.0f, 8388661));
        cv8 cv8Var = new cv8(bm.M(16.0f), k0cVar, context, false);
        this.r = cv8Var;
        cv8Var.setIcon(R.raw.unlock_icon);
        cv8Var.b(wi6.M0(2131743353, null), new e44(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cv8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = bm.M(1.0f);
            marginLayoutParams.topMargin = bm.M(1.0f);
            int M2 = bm.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) cv8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = bm.M(5.0f);
            marginLayoutParams2.topMargin = bm.M(-0.5f);
            cv8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, o6f.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        b44 b44Var = this.x;
        if (b44Var == null) {
            return;
        }
        boolean z2 = b44Var.f;
        n54 n54Var = this.H;
        byte b = (this.x.e || znc.h(n54Var.d1).p() || n54Var.V0) ? this.x.g ? z2 || n54Var.q1.contains(Long.valueOf(b44Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        cv8 cv8Var = this.r;
        cv8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        xxa xxaVar = this.d;
        fd9 fd9Var = this.c;
        if (!z) {
            fd9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            fd9Var.setTranslationX(b == 1 ? 0.0f : -bm.M(16.0f));
            xxaVar.setTranslationX(b == 1 ? bm.M(16.0f) : 0.0f);
            cv8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            cv8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            cv8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            cv8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -bm.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fd9Var, (Property<fd9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? bm.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cv8Var, (Property<cv8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cv8Var, (Property<cv8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(cv8Var, (Property<cv8, Float>) property4, fArr6);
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet q0;
        TLRPC.TL_messages_stickerSet q02;
        n54 n54Var = this.H;
        int i3 = n54Var.d1;
        if (i == xw7.D0) {
            if (this.s != null && (q02 = uz6.e0(i3).q0(this.s.id)) != null && q02.set != null) {
                e eVar = n54Var.Z1;
                if (eVar == null) {
                    eVar = new vv0(this, (byte) 5);
                }
                l14.A0(eVar, q02, true, null, new nz3((Object) this, (byte) 6));
                this.s = null;
            }
            if (this.w == null || (q0 = uz6.e0(i3).q0(this.w.id)) == null || q0.set == null) {
                return;
            }
            e eVar2 = n54Var.Z1;
            if (eVar2 == null) {
                eVar2 = new vv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            z24 z24Var = new z24(this, q0, (byte) 1);
            Pattern pattern = l14.L1;
            if (eVar3.getFragmentView() != null) {
                uz6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), q0, null, 0, eVar3, null, true, true, z24Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.H.d1).n(this, xw7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.x(p0c.X6));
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
        int M = bm.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        xxa xxaVar = this.d;
        xxaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(bm.M(4.0f) + xxaVar.getTextWidth());
            float M2 = bm.M(4.0f) + (xxaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = bm.M(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        n54 n54Var = this.H;
        try {
            int x = n54Var.x(p0c.xi);
            int x2 = n54Var.x(p0c.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    p0c.F1(textView.getBackground(), x, false);
                    p0c.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    p0c.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
