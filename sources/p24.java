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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p24 extends FrameLayout implements vsb, jr7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ x34 H;
    public int a;
    public int b;
    public final u69 c;
    public final dra d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final ep8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public l24 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(x34 x34Var, Context context) {
        super(context);
        this.H = x34Var;
        ztb ztbVar = aub.a;
        u69 u69Var = new u69(context);
        this.c = u69Var;
        u69Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = ctb.Lf;
        ysb ysbVar = x34Var.a2;
        aub.s(u69Var, i, ysbVar, PorterDuff.Mode.SRC_ATOP);
        addView(u69Var, uxe.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        dra draVar = new dra(context);
        this.d = draVar;
        draVar.setTextSize(15);
        aub.W(draVar, i, ysbVar);
        draVar.setTypeface(gl.o());
        draVar.setOnClickListener(new o24(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        aub.X(textView, i, ysbVar);
        textView.setTypeface(gl.o());
        int M = gl.M(8.0f);
        int i2 = ctb.Ef;
        ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.12f, x34Var.y(i2)));
        wtb K = aub.K(0.12f, i2);
        textView.setBackground(b0);
        aub.j(textView, b0, K, null, ysbVar);
        textView.setPadding(gl.M(6.0f), gl.M(1.5f), gl.M(6.0f), gl.M(1.5f));
        textView.setText(ve6.M0(2131749190, null));
        draVar.setEllipsizeByGradient(true);
        addView(draVar, uxe.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, uxe.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(gl.M(11.0f), gl.M(11.0f), gl.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new o24(this, (byte) 1));
        addView(frameLayout, uxe.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(ve6.M0(2131754479, null));
        aub.X(textView2, ctb.Ji, ysbVar);
        int i3 = ctb.Fi;
        textView2.setBackground(usb.d(x34Var.y(i3), x34Var.y(ctb.Hi), 16.0f));
        textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new o24(this, (byte) 2));
        frameLayout.addView(textView2, uxe.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setText(ve6.M0(2131744504, null));
        aub.X(textView3, ctb.Ii, ysbVar);
        textView3.setBackground(usb.d(0, x34Var.y(i3) & 452984831, 16.0f));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(gl.M(4.0f));
        textView3.setOnClickListener(new o24(this, (byte) 3));
        frameLayout.addView(textView3, uxe.h(-2.0f, 26.0f, 8388661));
        ep8 ep8Var = new ep8(gl.M(16.0f), ysbVar, context, false);
        this.r = ep8Var;
        ep8Var.setIcon(R.raw.unlock_icon);
        ep8Var.b(ve6.M0(2131743523, null), new o24(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ep8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = gl.M(1.0f);
            marginLayoutParams.topMargin = gl.M(1.0f);
            int M2 = gl.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ep8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = gl.M(5.0f);
            marginLayoutParams2.topMargin = gl.M(-0.5f);
            ep8Var.getChildAt(0).setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, uxe.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        l24 l24Var = this.x;
        if (l24Var == null) {
            return;
        }
        boolean z2 = l24Var.f;
        x34 x34Var = this.H;
        byte b = (this.x.e || bgc.h(x34Var.d1).p() || x34Var.V0) ? this.x.g ? z2 || x34Var.q1.contains(Long.valueOf(l24Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        ep8 ep8Var = this.r;
        ep8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        dra draVar = this.d;
        u69 u69Var = this.c;
        if (!z) {
            u69Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            u69Var.setTranslationX(b == 1 ? 0.0f : -gl.M(16.0f));
            draVar.setTranslationX(b == 1 ? gl.M(16.0f) : 0.0f);
            ep8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            ep8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            ep8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            ep8Var.setVisibility(b == 1 ? 0 : 8);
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
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? gl.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ep8Var, (Property<ep8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ep8Var, (Property<ep8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ep8Var, (Property<ep8, Float>) property4, fArr6);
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
        this.G.addListener(new gz1(this, b, (byte) 1));
        this.G.setDuration(250L);
        this.G.setInterpolator(new OvershootInterpolator(1.02f));
        this.G.start();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        x34 x34Var = this.H;
        int i3 = x34Var.d1;
        if (i == nr7.B0) {
            if (this.s != null && (p02 = ov6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = x34Var.Z1;
                if (eVar == null) {
                    eVar = new cv0(this, (byte) 5);
                }
                uz3.z0(eVar, p02, true, null, new px3(this, (byte) 7));
                this.s = null;
            }
            if (this.w == null || (p0 = ov6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = x34Var.Z1;
            if (eVar2 == null) {
                eVar2 = new cv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            i14 i14Var = new i14(this, p0, (byte) 2);
            Pattern pattern = uz3.L1;
            if (eVar3.getFragmentView() != null) {
                ov6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, i14Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.H.d1).n(this, nr7.B0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.y(ctb.d7));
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
        dra draVar = this.d;
        draVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(gl.M(4.0f) + draVar.getTextWidth());
            float M2 = gl.M(4.0f) + (draVar.getMaxTextWidth() - measuredWidth);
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

    @Override // vsb
    public final void updateColors() {
        x34 x34Var = this.H;
        try {
            int y = x34Var.y(ctb.Fi);
            int y2 = x34Var.y(ctb.Hi);
            if (y != this.a || y2 != this.b) {
                this.a = y;
                this.b = y2;
                TextView textView = this.h;
                if (textView != null) {
                    ctb.F1(textView.getBackground(), y, false);
                    ctb.F1(textView.getBackground(), y2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    ctb.F1(textView2.getBackground(), y & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
