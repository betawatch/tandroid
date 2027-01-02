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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e0 extends nz0 implements fq7 {
    public final afb R1;
    public final td S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final e61 Z1;
    public jgf a2;
    public int b2;
    public final bfb[] c2;
    public int d2;

    public e0(Context context, afb afbVar, ave aveVar) {
        super(context, null, false, false, 2, aveVar);
        byte b = 0;
        this.b2 = 0;
        td U1 = rd7.w1(this.a).U1();
        this.S1 = U1;
        U1.b();
        this.R1 = afbVar;
        bfb[] bfbVarArr = new bfb[rd7.w1(this.a).r4.h0.f()];
        this.c2 = bfbVarArr;
        if (afbVar instanceof cfb) {
            bfbVarArr[0] = ((cfb) afbVar).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = eve.A6;
        fwe.s(imageView, i, aveVar, PorterDuff.Mode.SRC_ATOP);
        km9 d0 = eve.d0(eve.q1(0.1f, eve.u0(i, this.K0)), 1, -1);
        bwe K = fwe.K(0.1f, i);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, K, aveVar);
        this.b.addView(imageView, f2i.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        bai.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = pm.M(100.0f);
        int i2 = eve.X5;
        ShapeDrawable I = eve.I(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        frameLayout2.setBackground(I);
        fwe.j(frameLayout2, I, M2, null, aveVar);
        frameLayout.addView(frameLayout2, f2i.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        vf0Var.setAnimatedEmojiDrawable(new en(4, this.a, afbVar.emoji_id));
        frameLayout2.addView(vf0Var, f2i.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        vd4.x(textView, i, aveVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(afbVar.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        fwe.X(textView2, i, aveVar);
        textView2.setTextSize(1, 14.0f);
        s98.o(textView2, 17, null, 2131754963);
        this.n1.setTitle(afbVar.title);
        int i3 = eve.U6;
        this.d0 = i3;
        p0(eve.u0(i3, this.K0));
        a89 a89Var = this.m1;
        int i4 = this.v0;
        a89Var.setPadding(i4, 0, i4, pm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = pm.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(q33.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(pm.M(16.0f), pm.M(6.0f), pm.M(16.0f), pm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, eve.u0(i3, this.K0)), eve.u0(i3, this.K0), eve.u0(i3, this.K0)}));
        FrameLayout.LayoutParams e = f2i.e(-1, -2, 80);
        int i5 = e.leftMargin;
        int i6 = this.v0;
        e.leftMargin = i5 + i6;
        e.rightMargin += i6;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = f2i.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i7 = d.leftMargin;
        int i8 = this.v0;
        d.leftMargin = i7 + i8;
        d.rightMargin += i8;
        this.b.addView(frameLayout4, d);
        e61 g = dja.g(24, aveVar, context, true);
        this.Z1 = g;
        g.setText(md6.M0(U0() ? 2131754977 : 2131755002, null));
        g.setOnClickListener(new b0(this, afbVar, aveVar, b));
        frameLayout3.addView(g, f2i.e(-1, 48, jq7.D1));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = pm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) md6.M0(2131748415, null));
            hc6 hc6Var = new hc6(null, M, 0, null);
            hc6Var.f = pm.M(6.0f);
            hc6Var.h = 0.5f;
            hc6Var.n = true;
            spannableStringBuilder.setSpan(hc6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new d(this, (byte) 1), this.K0);
        this.a2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        afb afbVar = this.R1;
        return afbVar == null ? "" : afbVar.title;
    }

    @Override // nz0
    public final void H0(float f) {
        kz0 kz0Var = this.n1;
        nka titleTextView = kz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = kz0Var.getTranslationY() + pm.m;
        int height = kz0Var.getHeight() - pm.m;
        this.T1.setTranslationY(((1.0f - f) * pm.M(28.0f)) + ((height - r3.getHeight()) / 2.0f) + translationY);
    }

    public final boolean U0() {
        afb afbVar = this.R1;
        if (afbVar instanceof cfb) {
            cfb cfbVar = (cfb) afbVar;
            int i = 0;
            while (true) {
                td tdVar = this.S1;
                if (i >= tdVar.b.size()) {
                    break;
                }
                afb afbVar2 = (afb) tdVar.b.get(i);
                if ((afbVar2 instanceof cfb) && ((cfb) afbVar2).id == cfbVar.id) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.f4) {
            this.Z1.setText(md6.M0(U0() ? 2131754977 : 2131755002, null));
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        jq7.f(this.a).n(this, jq7.f4);
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int u0 = eve.u0(eve.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                p0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        jq7.f(this.a).b(this, jq7.f4);
    }
}
