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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k34 extends FrameLayout implements evb, nt7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final /* synthetic */ s44 H;
    public int a;
    public int b;
    public final x89 c;
    public final gta d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final dr8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public g34 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k34(s44 s44Var, Context context) {
        super(context);
        this.H = s44Var;
        iwb iwbVar = jwb.a;
        x89 x89Var = new x89(context);
        this.c = x89Var;
        x89Var.f(R.raw.unlock_icon, 24, 24, null);
        int i = lvb.Lf;
        hvb hvbVar = s44Var.a2;
        jwb.s(x89Var, i, hvbVar, PorterDuff.Mode.SRC_ATOP);
        addView(x89Var, j0f.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.d = gtaVar;
        gtaVar.setTextSize(15);
        jwb.W(gtaVar, i, hvbVar);
        gtaVar.setTypeface(pl.o());
        gtaVar.setOnClickListener(new j34(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        jwb.X(textView, i, hvbVar);
        textView.setTypeface(pl.o());
        int M = pl.M(8.0f);
        int i2 = lvb.Ef;
        ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.12f, s44Var.x(i2)));
        fwb K = jwb.K(0.12f, i2);
        textView.setBackground(b0);
        jwb.j(textView, b0, K, null, hvbVar);
        textView.setPadding(pl.M(6.0f), pl.M(1.5f), pl.M(6.0f), pl.M(1.5f));
        textView.setText(ag6.M0(2131749190, null));
        gtaVar.setEllipsizeByGradient(true);
        addView(gtaVar, j0f.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, j0f.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(pl.M(11.0f), pl.M(11.0f), pl.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new j34(this, (byte) 1));
        addView(frameLayout, j0f.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(ag6.M0(2131754479, null));
        jwb.X(textView2, lvb.Ji, hvbVar);
        int i3 = lvb.Fi;
        textView2.setBackground(dvb.d(s44Var.x(i3), s44Var.x(lvb.Hi), 16.0f));
        textView2.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new j34(this, (byte) 2));
        frameLayout.addView(textView2, j0f.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pl.o());
        textView3.setText(ag6.M0(2131744453, null));
        jwb.X(textView3, lvb.Ii, hvbVar);
        textView3.setBackground(dvb.d(0, s44Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(pl.M(4.0f));
        textView3.setOnClickListener(new j34(this, (byte) 3));
        frameLayout.addView(textView3, j0f.h(-2.0f, 26.0f, 8388661));
        dr8 dr8Var = new dr8(pl.M(16.0f), hvbVar, context, false);
        this.r = dr8Var;
        dr8Var.setIcon(R.raw.unlock_icon);
        dr8Var.b(ag6.M0(2131743472, null), new j34(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dr8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pl.M(1.0f);
            marginLayoutParams.topMargin = pl.M(1.0f);
            int M2 = pl.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) dr8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = pl.M(5.0f);
            marginLayoutParams2.topMargin = pl.M(-0.5f);
            dr8Var.getChildAt(0).setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, j0f.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        char c;
        float f;
        g34 g34Var = this.x;
        if (g34Var == null) {
            return;
        }
        boolean z2 = g34Var.f;
        s44 s44Var = this.H;
        byte b = (this.x.e || nic.h(s44Var.d1).p() || s44Var.V0) ? this.x.g ? z2 || s44Var.q1.contains(Long.valueOf(g34Var.b.id)) ? (byte) 3 : (byte) 2 : (byte) 0 : (byte) 1;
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
        dr8 dr8Var = this.r;
        dr8Var.setEnabled(z3);
        boolean z4 = b == 2;
        TextView textView = this.h;
        textView.setEnabled(z4);
        boolean z5 = b == 3;
        TextView textView2 = this.n;
        textView2.setEnabled(z5);
        gta gtaVar = this.d;
        x89 x89Var = this.c;
        if (!z) {
            x89Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            x89Var.setTranslationX(b == 1 ? 0.0f : -pl.M(16.0f));
            gtaVar.setTranslationX(b == 1 ? pl.M(16.0f) : 0.0f);
            dr8Var.setAlpha(b == 1 ? 1.0f : 0.0f);
            dr8Var.setScaleX(b == 1 ? 1.0f : 0.6f);
            dr8Var.setScaleY(b == 1 ? 1.0f : 0.6f);
            dr8Var.setVisibility(b == 1 ? 0 : 8);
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
            f = -pl.M(16.0f);
        }
        float[] fArr = new float[1];
        fArr[c] = f;
        Property property = FrameLayout.TRANSLATION_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property, fArr);
        float[] fArr2 = new float[1];
        fArr2[c] = b == 1 ? 1.0f : 0.0f;
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property2, fArr2);
        float[] fArr3 = new float[1];
        fArr3[c] = b == 1 ? pl.M(16.0f) : 0.0f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property, fArr3);
        float[] fArr4 = new float[1];
        fArr4[c] = b == 1 ? 1.0f : 0.0f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(dr8Var, (Property<dr8, Float>) property2, fArr4);
        float[] fArr5 = new float[1];
        fArr5[c] = b == 1 ? 1.0f : 0.6f;
        Property property3 = FrameLayout.SCALE_X;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(dr8Var, (Property<dr8, Float>) property3, fArr5);
        float[] fArr6 = new float[1];
        fArr6[c] = b == 1 ? 1.0f : 0.6f;
        Property property4 = FrameLayout.SCALE_Y;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(dr8Var, (Property<dr8, Float>) property4, fArr6);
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
        this.G.addListener(new tz1(this, b, (byte) 1));
        this.G.setDuration(250L);
        this.G.setInterpolator(new OvershootInterpolator(1.02f));
        this.G.start();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        s44 s44Var = this.H;
        int i3 = s44Var.d1;
        if (i == rt7.D0) {
            if (this.s != null && (p02 = sw6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = s44Var.Z1;
                if (eVar == null) {
                    eVar = new pv0(this, (byte) 5);
                }
                p04.z0(eVar, p02, true, null, new zx3(this, (byte) 8));
                this.s = null;
            }
            if (this.w == null || (p0 = sw6.d0(i3).p0(this.w.id)) == null || p0.set == null) {
                return;
            }
            e eVar2 = s44Var.Z1;
            if (eVar2 == null) {
                eVar2 = new pv0(this, (byte) 5);
            }
            e eVar3 = eVar2;
            d24 d24Var = new d24(this, p0, (byte) 2);
            Pattern pattern = p04.L1;
            if (eVar3.getFragmentView() != null) {
                sw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, d24Var, false);
            }
            this.w = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.H.d1).n(this, rt7.D0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.x(lvb.d7));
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
        int M = pl.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        int measuredWidth = M + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() : 0);
        gta gtaVar = this.d;
        gtaVar.setRightPadding(measuredWidth);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(pl.M(4.0f) + gtaVar.getTextWidth());
            float M2 = pl.M(4.0f) + (gtaVar.getMaxTextWidth() - measuredWidth);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = pl.M(this.F == 0 ? 10.0f : 15.0f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.F == 0 ? 32.0f : 42.0f), TLObject.FLAG_30));
    }

    @Override // evb
    public final void updateColors() {
        s44 s44Var = this.H;
        try {
            int x = s44Var.x(lvb.Fi);
            int x2 = s44Var.x(lvb.Hi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    lvb.F1(textView.getBackground(), x, false);
                    lvb.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    lvb.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
