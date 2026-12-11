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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q34 extends FrameLayout implements bwb, nu7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ y44 H;
    public int a;
    public int b;
    public final ca9 c;
    public final kua d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final fs8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public m34 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(y44 y44Var, Context context) {
        super(context);
        this.H = y44Var;
        gxb gxbVar = hxb.a;
        ca9 ca9Var = new ca9(context);
        this.c = ca9Var;
        ca9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = jwb.Lf;
        ewb ewbVar = y44Var.a2;
        hxb.s(ca9Var, i, ewbVar, PorterDuff.Mode.SRC_ATOP);
        addView(ca9Var, b1f.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.d = kuaVar;
        kuaVar.setTextSize(15);
        hxb.W(kuaVar, i, ewbVar);
        kuaVar.setTypeface(am.o());
        kuaVar.setOnClickListener(new p34(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        hxb.X(textView, i, ewbVar);
        textView.setTypeface(am.o());
        int M = am.M(8.0f);
        int i2 = jwb.Ef;
        ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.12f, y44Var.y(i2)));
        dxb K = hxb.K(0.12f, i2);
        textView.setBackground(b0);
        hxb.j(textView, b0, K, null, ewbVar);
        textView.setPadding(am.M(6.0f), am.M(1.5f), am.M(6.0f), am.M(1.5f));
        textView.setText(jh6.M0(2131749174, null));
        kuaVar.setEllipsizeByGradient(true);
        addView(kuaVar, b1f.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, b1f.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(am.M(11.0f), am.M(11.0f), am.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new p34(this, (byte) 1));
        addView(frameLayout, b1f.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setText(jh6.M0(2131754479, null));
        hxb.X(textView2, jwb.Hi, ewbVar);
        int i3 = jwb.Di;
        textView2.setBackground(awb.d(y44Var.y(i3), y44Var.y(jwb.Fi), 16.0f));
        textView2.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new p34(this, (byte) 2));
        frameLayout.addView(textView2, b1f.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(am.o());
        textView3.setText(jh6.M0(2131744431, null));
        hxb.X(textView3, jwb.Gi, ewbVar);
        textView3.setBackground(awb.d(0, y44Var.y(i3) & 452984831, 16.0f));
        textView3.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(am.M(4.0f));
        textView3.setOnClickListener(new p34(this, (byte) 3));
        frameLayout.addView(textView3, b1f.h(-2.0f, 26.0f, 8388661));
        fs8 fs8Var = new fs8(am.M(16.0f), ewbVar, context, false);
        this.r = fs8Var;
        fs8Var.setIcon(R.raw.unlock_icon);
        fs8Var.b(jh6.M0(2131743450, null), new p34(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fs8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = am.M(1.0f);
            marginLayoutParams.topMargin = am.M(1.0f);
            int M2 = am.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fs8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = am.M(5.0f);
            marginLayoutParams2.topMargin = am.M(-0.5f);
            fs8Var.getChildAt(0).setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, b1f.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        m34 m34Var = this.x;
        if (m34Var == null) {
            return;
        }
        boolean z2 = m34Var.f;
        y44 y44Var = this.H;
        byte b = (this.x.e || djc.h(y44Var.d1).p() || y44Var.V0) ? this.x.g ? z2 || y44Var.q1.contains(Long.valueOf(m34Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        fs8 fs8Var = this.r;
        fs8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        kua kuaVar = this.d;
        ca9 ca9Var = this.c;
        if (!z) {
            ca9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            ca9Var.setTranslationX(b == 1 ? 0.0f : -am.M(16.0f));
            kuaVar.setTranslationX(b == 1 ? am.M(16.0f) : 0.0f);
            fs8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            fs8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            fs8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            fs8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -am.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? am.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fs8Var, (Property<fs8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(fs8Var, (Property<fs8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(fs8Var, (Property<fs8, Float>) property4, fArr6);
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

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        y44 y44Var = this.H;
        int i3 = y44Var.d1;
        if (i == ru7.D0) {
            if (this.s != null && (p02 = rx6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = y44Var.Z1;
                if (eVar == null) {
                    eVar = new zv0(this, (byte) 5);
                }
                w04.z0(eVar, p02, true, null, new fy3(this, (byte) 8));
                this.s = null;
            }
            if (this.w == null || (p0 = rx6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = y44Var.Z1;
            if (eVar2 == null) {
                eVar2 = new zv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            g04 g04Var = new g04(this, p0, (byte) 3);
            Pattern pattern = w04.L1;
            if (eVar3.getFragmentView() != null) {
                rx6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, g04Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.H.d1).n(this, ru7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.y(jwb.d7));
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
        int M = am.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        kua kuaVar = this.d;
        kuaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(am.M(4.0f) + kuaVar.getTextWidth());
            float M2 = am.M(4.0f) + (kuaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = am.M(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        y44 y44Var = this.H;
        try {
            int y = y44Var.y(jwb.Di);
            int y2 = y44Var.y(jwb.Fi);
            if (y != this.a || y2 != this.b) {
                this.a = y;
                this.b = y2;
                TextView textView = this.h;
                if (textView != null) {
                    jwb.H1(textView.getBackground(), y, false);
                    jwb.H1(textView.getBackground(), y2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    jwb.H1(textView2.getBackground(), y & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
