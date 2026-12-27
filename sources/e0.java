// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e0 extends e11 implements m28 {
    public final TL_aicompose.AiComposeTone R1;
    public final vd S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final y71 Z1;
    public kce a2;
    public int b2;
    public final c0c[] c2;
    public int d2;

    public e0(Context context, TL_aicompose.AiComposeTone aiComposeTone, bqd bqdVar) {
        super(context, null, false, false, 2, bqdVar);
        byte b = 0;
        this.b2 = 0;
        vd U1 = wp7.w1(this.a).U1();
        this.S1 = U1;
        U1.b();
        this.R1 = aiComposeTone;
        c0c[] c0cVarArr = new c0c[wp7.w1(this.a).r4.g0.f()];
        this.c2 = c0cVarArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            c0cVarArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = fqd.A6;
        hrd.s(imageView, i, bqdVar, PorterDuff.Mode.SRC_ATOP);
        f3a d0 = fqd.d0(fqd.q1(0.1f, fqd.u0(i, this.K0)), 1, -1);
        drd K = hrd.K(0.1f, i);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, K, bqdVar);
        this.b.addView(imageView, hyg.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        y4h.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = an.M(100.0f);
        int i2 = fqd.X5;
        ShapeDrawable I = fqd.I(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        frameLayout2.setBackground(I);
        hrd.j(frameLayout2, I, M2, null, bqdVar);
        frameLayout.addView(frameLayout2, hyg.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setAnimatedEmojiDrawable(new pn(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(vg0Var, hyg.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        jl4.w(textView, i, bqdVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        hrd.X(textView2, i, bqdVar);
        textView2.setTextSize(1, 14.0f);
        dd9.p(textView2, 17, null, 2131754963);
        this.n1.setTitle(aiComposeTone.title);
        int i3 = fqd.U6;
        this.d0 = i3;
        p0(fqd.u0(i3, this.K0));
        pn9 pn9Var = this.m1;
        int i4 = this.v0;
        pn9Var.setPadding(i4, 0, i4, an.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = an.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(c93.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(an.M(16.0f), an.M(6.0f), an.M(16.0f), an.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, fqd.u0(i3, this.K0)), fqd.u0(i3, this.K0), fqd.u0(i3, this.K0)}));
        FrameLayout.LayoutParams e = hyg.e(-1, -2, 80);
        int i5 = e.leftMargin;
        int i6 = this.v0;
        e.leftMargin = i5 + i6;
        e.rightMargin += i6;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = hyg.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i7 = d.leftMargin;
        int i8 = this.v0;
        d.leftMargin = i7 + i8;
        d.rightMargin += i8;
        this.b.addView(frameLayout4, d);
        y71 g = uwb.g(24, bqdVar, context, true);
        this.Z1 = g;
        g.setText(oo6.M0(U0() ? 2131754977 : 2131755002, null));
        g.setOnClickListener(new b0(this, aiComposeTone, bqdVar, b));
        frameLayout3.addView(g, hyg.e(-1, 48, q28.D1));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = an.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) oo6.M0(2131748418, null));
            xn6 xn6Var = new xn6(null, M, 0, null);
            xn6Var.f = an.M(6.0f);
            xn6Var.h = 0.5f;
            xn6Var.n = true;
            spannableStringBuilder.setSpan(xn6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new d(this, (byte) 1), this.K0);
        this.a2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.R1;
        return aiComposeTone == null ? "" : aiComposeTone.title;
    }

    @Override // e11
    public final void H0(float f) {
        a11 a11Var = this.n1;
        j4b titleTextView = a11Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = a11Var.getTranslationY() + an.m;
        int height = a11Var.getHeight() - an.m;
        this.T1.setTranslationY(((1.0f - f) * an.M(28.0f)) + ((height - r3.getHeight()) / 2.0f) + translationY);
    }

    public final boolean U0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.R1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                vd vdVar = this.S1;
                if (i >= vdVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) vdVar.b.get(i);
                if ((aiComposeTone2 instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) aiComposeTone2).id == tL_aiComposeTone.id) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.f4) {
            this.Z1.setText(oo6.M0(U0() ? 2131754977 : 2131755002, null));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        q28.f(this.a).n(this, q28.f4);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int u0 = fqd.u0(fqd.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                p0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        q28.f(this.a).b(this, q28.f4);
    }
}
