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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h44 extends FrameLayout implements xxb, ov7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ p54 H;
    public int a;
    public int b;
    public final hb9 c;
    public final wva d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final jt8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public d44 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h44(p54 p54Var, Context context) {
        super(context);
        this.H = p54Var;
        fzb fzbVar = gzb.a;
        hb9 hb9Var = new hb9(context);
        this.c = hb9Var;
        hb9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = eyb.Ff;
        ayb aybVar = p54Var.a2;
        gzb.s(hb9Var, i, aybVar, PorterDuff.Mode.SRC_ATOP);
        addView(hb9Var, j3f.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.d = wvaVar;
        wvaVar.setTextSize(15);
        gzb.W(wvaVar, i, aybVar);
        wvaVar.setTypeface(bm.o());
        wvaVar.setOnClickListener(new g44(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        gzb.X(textView, i, aybVar);
        textView.setTypeface(bm.o());
        int M = bm.M(8.0f);
        int i2 = eyb.yf;
        ShapeDrawable Y = eyb.Y(M, eyb.p1(0.12f, p54Var.y(i2)));
        czb K = gzb.K(0.12f, i2);
        textView.setBackground(Y);
        gzb.j(textView, Y, K, null, aybVar);
        textView.setPadding(bm.M(6.0f), bm.M(1.5f), bm.M(6.0f), bm.M(1.5f));
        textView.setText(ii6.M0(2131749165, null));
        wvaVar.setEllipsizeByGradient(true);
        addView(wvaVar, j3f.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, j3f.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new g44(this, (byte) 1));
        addView(frameLayout, j3f.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(ii6.M0(2131754479, null));
        gzb.X(textView2, eyb.Bi, aybVar);
        int i3 = eyb.xi;
        textView2.setBackground(wxb.d(p54Var.y(i3), p54Var.y(eyb.zi), 16.0f));
        textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new g44(this, (byte) 2));
        frameLayout.addView(textView2, j3f.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setText(ii6.M0(2131744415, null));
        gzb.X(textView3, eyb.Ai, aybVar);
        textView3.setBackground(wxb.d(0, p54Var.y(i3) & 452984831, 16.0f));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(bm.M(4.0f));
        textView3.setOnClickListener(new g44(this, (byte) 3));
        frameLayout.addView(textView3, j3f.h(-2.0f, 26.0f, 8388661));
        jt8 jt8Var = new jt8(bm.M(16.0f), aybVar, context, false);
        this.r = jt8Var;
        jt8Var.setIcon(R.raw.unlock_icon);
        jt8Var.b(ii6.M0(2131743434, null), new g44(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jt8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = bm.M(1.0f);
            marginLayoutParams.topMargin = bm.M(1.0f);
            int M2 = bm.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) jt8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = bm.M(5.0f);
            marginLayoutParams2.topMargin = bm.M(-0.5f);
            jt8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, j3f.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        d44 d44Var = this.x;
        if (d44Var == null) {
            return;
        }
        boolean z2 = d44Var.f;
        p54 p54Var = this.H;
        byte b = (this.x.e || glc.h(p54Var.d1).p() || p54Var.V0) ? this.x.g ? z2 || p54Var.q1.contains(Long.valueOf(d44Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        jt8 jt8Var = this.r;
        jt8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        wva wvaVar = this.d;
        hb9 hb9Var = this.c;
        if (!z) {
            hb9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            hb9Var.setTranslationX(b == 1 ? 0.0f : -bm.M(16.0f));
            wvaVar.setTranslationX(b == 1 ? bm.M(16.0f) : 0.0f);
            jt8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            jt8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            jt8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            jt8Var.setVisibility(b == 1 ? 0 : 8);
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
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hb9Var, (Property<hb9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? bm.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wvaVar, (Property<wva, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(jt8Var, (Property<jt8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(jt8Var, (Property<jt8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(jt8Var, (Property<jt8, Float>) property4, fArr6);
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

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        p54 p54Var = this.H;
        int i3 = p54Var.d1;
        if (i == sv7.D0) {
            if (this.s != null && (p02 = qy6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = p54Var.Z1;
                if (eVar == null) {
                    eVar = new zv0(this, (byte) 5);
                }
                m14.z0(eVar, p02, true, null, new wy3(this, (byte) 8));
                this.s = null;
            }
            if (this.w == null || (p0 = qy6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = p54Var.Z1;
            if (eVar2 == null) {
                eVar2 = new zv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            a34 a34Var = new a34(this, p0, (byte) 1);
            Pattern pattern = m14.L1;
            if (eVar3.getFragmentView() != null) {
                qy6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, a34Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.H.d1).n(this, sv7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.y(eyb.X6));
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
        wva wvaVar = this.d;
        wvaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(bm.M(4.0f) + wvaVar.getTextWidth());
            float M2 = bm.M(4.0f) + (wvaVar.getMaxTextWidth() - measuredWidth);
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

    @Override // xxb
    public final void updateColors() {
        p54 p54Var = this.H;
        try {
            int y = p54Var.y(eyb.xi);
            int y2 = p54Var.y(eyb.zi);
            if (y != this.a || y2 != this.b) {
                this.a = y;
                this.b = y2;
                TextView textView = this.h;
                if (textView != null) {
                    eyb.F1(textView.getBackground(), y, false);
                    eyb.F1(textView.getBackground(), y2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    eyb.F1(textView2.getBackground(), y & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
