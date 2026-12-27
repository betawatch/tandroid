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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b84 extends FrameLayout implements hrd, a38 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final /* synthetic */ j94 K;
    public int a;
    public int b;
    public final tj9 c;
    public final i5b d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final n19 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public x74 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b84(j94 j94Var, Context context) {
        super(context);
        this.K = j94Var;
        psd psdVar = qsd.a;
        tj9 tj9Var = new tj9(context);
        this.c = tj9Var;
        tj9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = ord.Ff;
        krd krdVar = j94Var.d2;
        qsd.s(tj9Var, i, krdVar, PorterDuff.Mode.SRC_ATOP);
        addView(tj9Var, tzg.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        i5bVar.setTextSize(15);
        qsd.W(i5bVar, i, krdVar);
        i5bVar.setTypeface(an.o());
        i5bVar.setOnClickListener(new a84(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        qsd.X(textView, i, krdVar);
        textView.setTypeface(an.o());
        int M = an.M(8.0f);
        int i2 = ord.yf;
        ShapeDrawable Z = ord.Z(M, ord.q1(0.12f, j94Var.x(i2)));
        msd K = qsd.K(0.12f, i2);
        textView.setBackground(Z);
        qsd.j(textView, Z, K, null, krdVar);
        textView.setPadding(an.M(6.0f), an.M(1.5f), an.M(6.0f), an.M(1.5f));
        textView.setText(qo6.M0(2131749086, null));
        i5bVar.setEllipsizeByGradient(true);
        addView(i5bVar, tzg.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, tzg.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new a84(this, (byte) 1));
        addView(frameLayout, tzg.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(qo6.M0(2131754479, null));
        qsd.X(textView2, ord.Bi, krdVar);
        int i3 = ord.xi;
        textView2.setBackground(grd.d(j94Var.x(i3), j94Var.x(ord.zi), 16.0f));
        textView2.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new a84(this, (byte) 2));
        frameLayout.addView(textView2, tzg.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.o());
        textView3.setText(qo6.M0(2131744308, null));
        qsd.X(textView3, ord.Ai, krdVar);
        textView3.setBackground(grd.d(0, j94Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(an.M(4.0f));
        textView3.setOnClickListener(new a84(this, (byte) 3));
        frameLayout.addView(textView3, tzg.h(-2.0f, 26.0f, 8388661));
        n19 n19Var = new n19(an.M(16.0f), krdVar, context, false);
        this.r = n19Var;
        n19Var.setIcon(R.raw.unlock_icon);
        n19Var.b(qo6.M0(2131743325, null), new a84(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n19Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = an.M(1.0f);
            marginLayoutParams.topMargin = an.M(1.0f);
            int M2 = an.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) n19Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = an.M(5.0f);
            marginLayoutParams2.topMargin = an.M(-0.5f);
            n19Var.getChildAt(0).setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, tzg.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        x74 x74Var = this.x;
        if (x74Var == null) {
            return;
        }
        boolean z2 = x74Var.f;
        j94 j94Var = this.K;
        byte b = (this.x.e || mfe.h(j94Var.g1).p() || j94Var.Y0) ? this.x.g ? z2 || j94Var.t1.contains(Long.valueOf(x74Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        n19 n19Var = this.r;
        n19Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        i5b i5bVar = this.d;
        tj9 tj9Var = this.c;
        if (!z) {
            tj9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            tj9Var.setTranslationX(b == 1 ? 0.0f : -an.M(16.0f));
            i5bVar.setTranslationX(b == 1 ? an.M(16.0f) : 0.0f);
            n19Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            n19Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            n19Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            n19Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -an.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? an.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(n19Var, (Property<n19, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(n19Var, (Property<n19, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(n19Var, (Property<n19, Float>) property4, fArr6);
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
        this.J.addListener(new iz1(this, b, (byte) 1));
        this.J.setDuration(250L);
        this.J.setInterpolator(new OvershootInterpolator(1.02f));
        this.J.start();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet q0;
        TLRPC.TL_messages_stickerSet q02;
        j94 j94Var = this.K;
        int i3 = j94Var.g1;
        if (i == e38.D0) {
            if (this.s != null && (q02 = q57.e0(i3).q0(this.s.id)) != null && q02.set != null) {
                e eVar = j94Var.c2;
                if (eVar == null) {
                    eVar = new hx0(this, (byte) 5);
                }
                i54.A0(eVar, q02, true, null, new g24((Object) this, (byte) 10));
                this.s = null;
            }
            if (this.w == null || (q0 = q57.e0(i3).q0(this.w.id)) == null || q0.set == null) {
                return;
            }
            e eVar2 = j94Var.c2;
            if (eVar2 == null) {
                eVar2 = new hx0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            e34 e34Var = new e34(this, q0, (byte) 4);
            Pattern pattern = i54.O1;
            if (eVar3.getFragmentView() != null) {
                q57.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), q0, null, 0, eVar3, null, true, true, e34Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.K.g1).n(this, e38.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.x(ord.X6));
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
        int M = an.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        i5b i5bVar = this.d;
        i5bVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(an.M(4.0f) + i5bVar.getTextWidth());
            float M2 = an.M(4.0f) + (i5bVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = an.M(this.I == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.I == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        j94 j94Var = this.K;
        try {
            int x = j94Var.x(ord.xi);
            int x2 = j94Var.x(ord.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    ord.G1(textView.getBackground(), x, false);
                    ord.G1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    ord.G1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
