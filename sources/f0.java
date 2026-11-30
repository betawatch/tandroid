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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f0 extends oy0 implements ap7 {
    public final TL_aicompose.AiComposeTone S1;
    public final ic T1;
    public final ImageView U1;
    public final FrameLayout V1;
    public final TextView W1;
    public final TextView X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final d51 a2;
    public ccc b2;
    public int c2;
    public final TL_aicompose.aiComposeToneExample[] d2;
    public int e2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, kqb kqbVar) {
        super(context, null, false, false, 2, kqbVar);
        byte b = 0;
        this.c2 = 0;
        ic Q1 = ce7.s1(this.a).Q1();
        this.T1 = Q1;
        Q1.b();
        this.S1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[ce7.s1(this.a).l4.a0.f()];
        this.d2 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.U1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = pqb.G6;
        nrb.s(imageView, i, kqbVar, PorterDuff.Mode.SRC_ATOP);
        hf0 f0 = pqb.f0(pqb.p1(0.1f, pqb.v0(i, this.J0)), 1, -1);
        jrb K = nrb.K(0.1f, i);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, K, kqbVar);
        this.b.addView(imageView, que.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        g1f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = gl.M(100.0f);
        int i2 = pqb.d6;
        ShapeDrawable K2 = pqb.K(M, pqb.v0(i2, kqbVar));
        jrb M2 = nrb.M(i2);
        frameLayout2.setBackground(K2);
        nrb.j(frameLayout2, K2, M2, null, kqbVar);
        frameLayout.addView(frameLayout2, que.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setAnimatedEmojiDrawable(new vl(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(de0Var, que.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.W1 = textView;
        me4.w(textView, i, kqbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.X1 = textView2;
        nrb.X(textView2, i, kqbVar);
        textView2.setTextSize(1, 14.0f);
        ck9.q(textView2, 17, null, 2131754963);
        this.o1.setTitle(aiComposeTone.title);
        int i3 = pqb.a7;
        this.b0 = i3;
        s0(pqb.v0(i3, this.J0));
        l99 l99Var = this.n1;
        int i4 = this.u0;
        l99Var.setPadding(i4, 0, i4, gl.M(66.0f));
        this.n1.setClipToPadding(false);
        this.n1.u1();
        this.n1.setOnItemClickListener(new u(this, (byte) 1));
        this.F1 = false;
        this.E1 = gl.M(36.0f);
        this.u1 = 0.35f;
        this.I1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(t43.h);
        e0Var.n(350L);
        this.n1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Y1 = frameLayout3;
        frameLayout3.setPadding(gl.M(16.0f), gl.M(6.0f), gl.M(16.0f), gl.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, pqb.v0(i3, this.J0)), pqb.v0(i3, this.J0), pqb.v0(i3, this.J0)}));
        FrameLayout.LayoutParams e = que.e(-1, -2, 80);
        int i5 = e.leftMargin;
        int i6 = this.u0;
        e.leftMargin = i5 + i6;
        e.rightMargin += i6;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Z1 = frameLayout4;
        FrameLayout.LayoutParams d = que.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i7 = d.leftMargin;
        int i8 = this.u0;
        d.leftMargin = i7 + i8;
        d.rightMargin += i8;
        this.b.addView(frameLayout4, d);
        d51 i9 = mqb.i(24, kqbVar, context, true);
        this.a2 = i9;
        i9.setText(sc6.M0(Z0() ? 2131754977 : 2131755002, null));
        i9.setOnClickListener(new c0(this, aiComposeTone, kqbVar, b));
        frameLayout3.addView(i9, que.e(-1, 48, ep7.D1));
        this.b2.O(false);
    }

    public static SpannableStringBuilder a1() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = gl.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131748525, null));
            cc6 cc6Var = new cc6(null, M, 0, null);
            cc6Var.f = gl.M(6.0f);
            cc6Var.h = 0.5f;
            cc6Var.n = true;
            spannableStringBuilder.setSpan(cc6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.J0);
        this.b2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.S1;
        return aiComposeTone == null ? "" : aiComposeTone.title;
    }

    @Override // oy0
    public final void M0(float f) {
        ky0 ky0Var = this.o1;
        qoa titleTextView = ky0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = ky0Var.getTranslationY() + gl.m;
        int height = ky0Var.getHeight() - gl.m;
        this.U1.setTranslationY(((1.0f - f) * gl.M(28.0f)) + ((height - r3.getHeight()) / 2.0f) + translationY);
    }

    public final boolean Z0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.S1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                ic icVar = this.T1;
                if (i >= icVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) icVar.b.get(i);
                if ((aiComposeTone2 instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) aiComposeTone2).id == tL_aiComposeTone.id) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.b4) {
            this.a2.setText(sc6.M0(Z0() ? 2131754977 : 2131755002, null));
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        ep7.f(this.a).n(this, ep7.b4);
    }

    @Override // nx0
    public final void p0() {
        try {
            super.p0();
            int v0 = pqb.v0(pqb.a7, this.J0);
            if (v0 != this.e2) {
                this.e2 = v0;
                s0(v0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        ep7.f(this.a).b(this, ep7.b4);
    }
}
