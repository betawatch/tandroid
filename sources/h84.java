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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h84 extends FrameLayout implements e8c, f38 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final /* synthetic */ p94 K;
    public int a;
    public int b;
    public final yj9 c;
    public final p5b d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final q19 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public d84 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h84(p94 p94Var, Context context) {
        super(context);
        this.K = p94Var;
        m9c m9cVar = n9c.a;
        yj9 yj9Var = new yj9(context);
        this.c = yj9Var;
        yj9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = l8c.Ff;
        h8c h8cVar = p94Var.d2;
        n9c.s(yj9Var, i, h8cVar, PorterDuff.Mode.SRC_ATOP);
        addView(yj9Var, mgf.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        p5bVar.setTextSize(15);
        n9c.W(p5bVar, i, h8cVar);
        p5bVar.setTypeface(cn.o());
        p5bVar.setOnClickListener(new g84(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        n9c.X(textView, i, h8cVar);
        textView.setTypeface(cn.o());
        int M = cn.M(8.0f);
        int i2 = l8c.yf;
        ShapeDrawable Z = l8c.Z(M, l8c.q1(0.12f, p94Var.y(i2)));
        j9c K = n9c.K(0.12f, i2);
        textView.setBackground(Z);
        n9c.j(textView, Z, K, null, h8cVar);
        textView.setPadding(cn.M(6.0f), cn.M(1.5f), cn.M(6.0f), cn.M(1.5f));
        textView.setText(xo6.M0(2131749083, null));
        p5bVar.setEllipsizeByGradient(true);
        addView(p5bVar, mgf.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, mgf.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new g84(this, (byte) 1));
        addView(frameLayout, mgf.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131754479, null));
        n9c.X(textView2, l8c.Bi, h8cVar);
        int i3 = l8c.xi;
        textView2.setBackground(d8c.d(p94Var.y(i3), p94Var.y(l8c.zi), 16.0f));
        textView2.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new g84(this, (byte) 2));
        frameLayout.addView(textView2, mgf.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setText(xo6.M0(2131744305, null));
        n9c.X(textView3, l8c.Ai, h8cVar);
        textView3.setBackground(d8c.d(0, p94Var.y(i3) & 452984831, 16.0f));
        textView3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(cn.M(4.0f));
        textView3.setOnClickListener(new g84(this, (byte) 3));
        frameLayout.addView(textView3, mgf.h(-2.0f, 26.0f, 8388661));
        q19 q19Var = new q19(cn.M(16.0f), h8cVar, context, false);
        this.r = q19Var;
        q19Var.setIcon(R.raw.unlock_icon);
        q19Var.b(xo6.M0(2131743322, null), new g84(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q19Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = cn.M(1.0f);
            marginLayoutParams.topMargin = cn.M(1.0f);
            int M2 = cn.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) q19Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = cn.M(5.0f);
            marginLayoutParams2.topMargin = cn.M(-0.5f);
            q19Var.getChildAt(0).setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, mgf.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        d84 d84Var = this.x;
        if (d84Var == null) {
            return;
        }
        boolean z2 = d84Var.f;
        p94 p94Var = this.K;
        byte b = (this.x.e || hwc.h(p94Var.g1).p() || p94Var.Y0) ? this.x.g ? z2 || p94Var.t1.contains(Long.valueOf(d84Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        q19 q19Var = this.r;
        q19Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        p5b p5bVar = this.d;
        yj9 yj9Var = this.c;
        if (!z) {
            yj9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            yj9Var.setTranslationX(b == 1 ? 0.0f : -cn.M(16.0f));
            p5bVar.setTranslationX(b == 1 ? cn.M(16.0f) : 0.0f);
            q19Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            q19Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            q19Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            q19Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -cn.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? cn.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(q19Var, (Property<q19, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(q19Var, (Property<q19, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(q19Var, (Property<q19, Float>) property4, fArr6);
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
        this.J.addListener(new pz1(this, b, (byte) 1));
        this.J.setDuration(250L);
        this.J.setInterpolator(new OvershootInterpolator(1.02f));
        this.J.start();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet q0;
        TLRPC.TL_messages_stickerSet q02;
        p94 p94Var = this.K;
        int i3 = p94Var.g1;
        if (i == j38.D0) {
            if (this.s != null && (q02 = x57.e0(i3).q0(this.s.id)) != null && q02.set != null) {
                e eVar = p94Var.c2;
                if (eVar == null) {
                    eVar = new mx0(this, (byte) 5);
                }
                o54.A0(eVar, q02, true, null, new j24((Object) this, (byte) 11));
                this.s = null;
            }
            if (this.w == null || (q0 = x57.e0(i3).q0(this.w.id)) == null || q0.set == null) {
                return;
            }
            e eVar2 = p94Var.c2;
            if (eVar2 == null) {
                eVar2 = new mx0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            j34 j34Var = new j34(this, q0, (byte) 4);
            Pattern pattern = o54.O1;
            if (eVar3.getFragmentView() != null) {
                x57.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), q0, null, 0, eVar3, null, true, true, j34Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.K.g1).n(this, j38.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.y(l8c.X6));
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
        int M = cn.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        p5b p5bVar = this.d;
        p5bVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(cn.M(4.0f) + p5bVar.getTextWidth());
            float M2 = cn.M(4.0f) + (p5bVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = cn.M(this.I == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(this.I == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        p94 p94Var = this.K;
        try {
            int y = p94Var.y(l8c.xi);
            int y2 = p94Var.y(l8c.zi);
            if (y != this.a || y2 != this.b) {
                this.a = y;
                this.b = y2;
                TextView textView = this.h;
                if (textView != null) {
                    l8c.G1(textView.getBackground(), y, false);
                    l8c.G1(textView.getBackground(), y2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    l8c.G1(textView2.getBackground(), y & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
