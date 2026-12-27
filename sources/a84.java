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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a84 extends FrameLayout implements ypd, m28 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final /* synthetic */ i94 K;
    public int a;
    public int b;
    public final ti9 c;
    public final j4b d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final n09 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public w74 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a84(i94 i94Var, Context context) {
        super(context);
        this.K = i94Var;
        grd grdVar = hrd.a;
        ti9 ti9Var = new ti9(context);
        this.c = ti9Var;
        ti9Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = fqd.Ff;
        bqd bqdVar = i94Var.d2;
        hrd.s(ti9Var, i, bqdVar, PorterDuff.Mode.SRC_ATOP);
        addView(ti9Var, hyg.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.d = j4bVar;
        j4bVar.setTextSize(15);
        hrd.W(j4bVar, i, bqdVar);
        j4bVar.setTypeface(an.o());
        j4bVar.setOnClickListener(new z74(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        hrd.X(textView, i, bqdVar);
        textView.setTypeface(an.o());
        int M = an.M(8.0f);
        int i2 = fqd.yf;
        ShapeDrawable Z = fqd.Z(M, fqd.q1(0.12f, i94Var.x(i2)));
        drd K = hrd.K(0.12f, i2);
        textView.setBackground(Z);
        hrd.j(textView, Z, K, null, bqdVar);
        textView.setPadding(an.M(6.0f), an.M(1.5f), an.M(6.0f), an.M(1.5f));
        textView.setText(oo6.M0(2131749086, null));
        j4bVar.setEllipsizeByGradient(true);
        addView(j4bVar, hyg.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, hyg.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new z74(this, (byte) 1));
        addView(frameLayout, hyg.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(oo6.M0(2131754479, null));
        hrd.X(textView2, fqd.Bi, bqdVar);
        int i3 = fqd.xi;
        textView2.setBackground(xpd.d(i94Var.x(i3), i94Var.x(fqd.zi), 16.0f));
        textView2.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new z74(this, (byte) 2));
        frameLayout.addView(textView2, hyg.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.o());
        textView3.setText(oo6.M0(2131744308, null));
        hrd.X(textView3, fqd.Ai, bqdVar);
        textView3.setBackground(xpd.d(0, i94Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(an.M(4.0f));
        textView3.setOnClickListener(new z74(this, (byte) 3));
        frameLayout.addView(textView3, hyg.h(-2.0f, 26.0f, 8388661));
        n09 n09Var = new n09(an.M(16.0f), bqdVar, context, false);
        this.r = n09Var;
        n09Var.setIcon(R.raw.unlock_icon);
        n09Var.b(oo6.M0(2131743325, null), new z74(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = an.M(1.0f);
            marginLayoutParams.topMargin = an.M(1.0f);
            int M2 = an.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) n09Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = an.M(5.0f);
            marginLayoutParams2.topMargin = an.M(-0.5f);
            n09Var.getChildAt(0).setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, hyg.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        w74 w74Var = this.x;
        if (w74Var == null) {
            return;
        }
        boolean z2 = w74Var.f;
        i94 i94Var = this.K;
        byte b = (this.x.e || aee.h(i94Var.g1).p() || i94Var.Y0) ? this.x.g ? z2 || i94Var.t1.contains(Long.valueOf(w74Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        n09 n09Var = this.r;
        n09Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        j4b j4bVar = this.d;
        ti9 ti9Var = this.c;
        if (!z) {
            ti9Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            ti9Var.setTranslationX(b == 1 ? 0.0f : -an.M(16.0f));
            j4bVar.setTranslationX(b == 1 ? an.M(16.0f) : 0.0f);
            n09Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            n09Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            n09Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            n09Var.setVisibility(b == 1 ? 0 : 8);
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
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? an.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(j4bVar, (Property<j4b, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(n09Var, (Property<n09, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(n09Var, (Property<n09, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(n09Var, (Property<n09, Float>) property4, fArr6);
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
        this.J.addListener(new hz1(this, b, (byte) 1));
        this.J.setDuration(250L);
        this.J.setInterpolator(new OvershootInterpolator(1.02f));
        this.J.start();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet q0;
        TLRPC.TL_messages_stickerSet q02;
        i94 i94Var = this.K;
        int i3 = i94Var.g1;
        if (i == q28.D0) {
            if (this.s != null && (q02 = c57.e0(i3).q0(this.s.id)) != null && q02.set != null) {
                e eVar = i94Var.c2;
                if (eVar == null) {
                    eVar = new hx0(this, (byte) 5);
                }
                h54.A0(eVar, q02, true, null, new f24((Object) this, (byte) 10));
                this.s = null;
            }
            if (this.w == null || (q0 = c57.e0(i3).q0(this.w.id)) == null || q0.set == null) {
                return;
            }
            e eVar2 = i94Var.c2;
            if (eVar2 == null) {
                eVar2 = new hx0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            d34 d34Var = new d34(this, q0, (byte) 4);
            Pattern pattern = h54.O1;
            if (eVar3.getFragmentView() != null) {
                c57.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), q0, null, 0, eVar3, null, true, true, d34Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.K.g1).n(this, q28.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.x(fqd.X6));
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
        j4b j4bVar = this.d;
        j4bVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(an.M(4.0f) + j4bVar.getTextWidth());
            float M2 = an.M(4.0f) + (j4bVar.getMaxTextWidth() - measuredWidth);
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

    @Override // ypd
    public final void updateColors() {
        i94 i94Var = this.K;
        try {
            int x = i94Var.x(fqd.xi);
            int x2 = i94Var.x(fqd.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    fqd.G1(textView.getBackground(), x, false);
                    fqd.G1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    fqd.G1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
