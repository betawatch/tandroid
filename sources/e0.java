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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e0 extends d01 implements ax7 {
    public final srb R1;
    public final rd S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final w61 Z1;
    public f8f a2;
    public int b2;
    public final trb[] c2;
    public int d2;

    public e0(Context context, srb srbVar, ule uleVar) {
        super(context, null, false, false, 2, uleVar);
        byte b = 0;
        this.b2 = 0;
        rd U1 = mk7.w1(this.a).U1();
        this.S1 = U1;
        U1.b();
        this.R1 = srbVar;
        trb[] trbVarArr = new trb[mk7.w1(this.a).r4.h0.f()];
        this.c2 = trbVarArr;
        if (srbVar instanceof urb) {
            trbVarArr[0] = ((urb) srbVar).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = yle.A6;
        ane.s(imageView, i, uleVar, PorterDuff.Mode.SRC_ATOP);
        qw9 d0 = yle.d0(yle.q1(0.1f, yle.u0(i, this.K0)), 1, -1);
        wme K = ane.K(0.1f, i);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, K, uleVar);
        this.b.addView(imageView, euh.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        u0i.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = nm.M(100.0f);
        int i2 = yle.X5;
        ShapeDrawable I = yle.I(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        frameLayout2.setBackground(I);
        ane.j(frameLayout2, I, M2, null, uleVar);
        frameLayout.addView(frameLayout2, euh.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setAnimatedEmojiDrawable(new cn(4, this.a, srbVar.emoji_id));
        frameLayout2.addView(cg0Var, euh.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        sh4.w(textView, i, uleVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(srbVar.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        ane.X(textView2, i, uleVar);
        textView2.setTextSize(1, 14.0f);
        y69.p(textView2, 17, null, 2131754963);
        this.n1.setTitle(srbVar.title);
        int i3 = yle.U6;
        this.d0 = i3;
        p0(yle.u0(i3, this.K0));
        ch9 ch9Var = this.m1;
        int i4 = this.v0;
        ch9Var.setPadding(i4, 0, i4, nm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = nm.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(i63.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(nm.M(16.0f), nm.M(6.0f), nm.M(16.0f), nm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i3, this.K0)), yle.u0(i3, this.K0), yle.u0(i3, this.K0)}));
        FrameLayout.LayoutParams e = euh.e(-1, -2, 80);
        int i5 = e.leftMargin;
        int i6 = this.v0;
        e.leftMargin = i5 + i6;
        e.rightMargin += i6;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = euh.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i7 = d.leftMargin;
        int i8 = this.v0;
        d.leftMargin = i7 + i8;
        d.rightMargin += i8;
        this.b.addView(frameLayout4, d);
        w61 h = mob.h(24, uleVar, context, true);
        this.Z1 = h;
        h.setText(fj6.M0(U0() ? 2131754977 : 2131755002, null));
        h.setOnClickListener(new b0(this, srbVar, uleVar, b));
        frameLayout3.addView(h, euh.e(-1, 48, ex7.D1));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = nm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131748415, null));
            xh6 xh6Var = new xh6(null, M, 0, null);
            xh6Var.f = nm.M(6.0f);
            xh6Var.h = 0.5f;
            xh6Var.n = true;
            spannableStringBuilder.setSpan(xh6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new d(this, (byte) 1), this.K0);
        this.a2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        srb srbVar = this.R1;
        return srbVar == null ? "" : srbVar.title;
    }

    @Override // d01
    public final void H0(float f) {
        a01 a01Var = this.n1;
        bwa titleTextView = a01Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = a01Var.getTranslationY() + nm.m;
        int height = a01Var.getHeight() - nm.m;
        this.T1.setTranslationY(((1.0f - f) * nm.M(28.0f)) + ((height - r3.getHeight()) / 2.0f) + translationY);
    }

    public final boolean U0() {
        srb srbVar = this.R1;
        if (srbVar instanceof urb) {
            urb urbVar = (urb) srbVar;
            int i = 0;
            while (true) {
                rd rdVar = this.S1;
                if (i >= rdVar.b.size()) {
                    break;
                }
                srb srbVar2 = (srb) rdVar.b.get(i);
                if ((srbVar2 instanceof urb) && ((urb) srbVar2).id == urbVar.id) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.f4) {
            this.Z1.setText(fj6.M0(U0() ? 2131754977 : 2131755002, null));
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        ex7.f(this.a).n(this, ex7.f4);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                p0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        ex7.f(this.a).b(this, ex7.f4);
    }
}
