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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e0 extends k11 implements f38 {
    public final TL_aicompose.AiComposeTone R1;
    public final vd S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final f81 Z1;
    public suc a2;
    public int b2;
    public final TL_aicompose.aiComposeToneExample[] c2;
    public int d2;

    public e0(Context context, TL_aicompose.AiComposeTone aiComposeTone, h8c h8cVar) {
        super(context, null, false, false, 2, h8cVar);
        byte b = 0;
        this.b2 = 0;
        vd T1 = pq7.v1(this.a).T1();
        this.S1 = T1;
        T1.b();
        this.R1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[pq7.v1(this.a).r4.h0.f()];
        this.c2 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = l8c.A6;
        n9c.s(imageView, i, h8cVar, PorterDuff.Mode.SRC_ATOP);
        l4a d0 = l8c.d0(l8c.q1(0.1f, l8c.u0(i, this.K0)), 1, -1);
        j9c K = n9c.K(0.1f, i);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, K, h8cVar);
        this.b.addView(imageView, mgf.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        anf.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = cn.M(100.0f);
        int i2 = l8c.X5;
        ShapeDrawable I = l8c.I(M, l8c.u0(i2, h8cVar));
        j9c M2 = n9c.M(i2);
        frameLayout2.setBackground(I);
        n9c.j(frameLayout2, I, M2, null, h8cVar);
        frameLayout.addView(frameLayout2, mgf.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setAnimatedEmojiDrawable(new rn(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(yg0Var, mgf.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        rl4.w(textView, i, h8cVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        n9c.X(textView2, i, h8cVar);
        textView2.setTextSize(1, 14.0f);
        dg9.q(textView2, 17, null, 2131754963);
        this.n1.setTitle(aiComposeTone.title);
        int i3 = l8c.U6;
        this.d0 = i3;
        o0(l8c.u0(i3, this.K0));
        uo9 uo9Var = this.m1;
        int i4 = this.v0;
        uo9Var.setPadding(i4, 0, i4, cn.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = cn.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(m93.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(cn.M(16.0f), cn.M(6.0f), cn.M(16.0f), cn.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, l8c.u0(i3, this.K0)), l8c.u0(i3, this.K0), l8c.u0(i3, this.K0)}));
        FrameLayout.LayoutParams e = mgf.e(-1, -2, 80);
        int i5 = e.leftMargin;
        int i6 = this.v0;
        e.leftMargin = i5 + i6;
        e.rightMargin += i6;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = mgf.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i7 = d.leftMargin;
        int i8 = this.v0;
        d.leftMargin = i7 + i8;
        d.rightMargin += i8;
        this.b.addView(frameLayout4, d);
        f81 g = xyb.g(24, h8cVar, context, true);
        this.Z1 = g;
        g.setText(xo6.M0(U0() ? 2131754977 : 2131755002, null));
        g.setOnClickListener(new b0(this, aiComposeTone, h8cVar, b));
        frameLayout3.addView(g, mgf.e(-1, 48, j38.D1));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = cn.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) xo6.M0(2131748415, null));
            go6 go6Var = new go6(null, M, 0, null);
            go6Var.f = cn.M(6.0f);
            go6Var.h = 0.5f;
            go6Var.n = true;
            spannableStringBuilder.setSpan(go6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.K0);
        this.a2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.R1;
        return aiComposeTone == null ? "" : aiComposeTone.title;
    }

    @Override // k11
    public final void H0(float f) {
        g11 g11Var = this.n1;
        p5b titleTextView = g11Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = g11Var.getTranslationY() + cn.m;
        int height = g11Var.getHeight() - cn.m;
        this.T1.setTranslationY(((1.0f - f) * cn.M(28.0f)) + ((height - r3.getHeight()) / 2.0f) + translationY);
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.f4) {
            this.Z1.setText(xo6.M0(U0() ? 2131754977 : 2131755002, null));
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        j38.f(this.a).n(this, j38.f4);
    }

    @Override // i01
    public final void l0() {
        try {
            super.l0();
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                o0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        j38.f(this.a).b(this, j38.f4);
    }
}
