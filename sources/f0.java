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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f0 extends wz0 implements nv7 {
    public final TL_aicompose.AiComposeTone O1;
    public final uc P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final o61 W1;
    public rjc X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, yxb yxbVar) {
        super(context, null, false, false, 2, yxbVar);
        byte b = 0;
        this.Y1 = 0;
        uc Q1 = lj7.s1(this.a).Q1();
        this.P1 = Q1;
        Q1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[lj7.s1(this.a).n4.c0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = cyb.A6;
        ezb.s(imageView, i, yxbVar, PorterDuff.Mode.SRC_ATOP);
        wv9 c0 = cyb.c0(cyb.p1(0.1f, cyb.u0(i, this.H0)), 1, -1);
        azb K = ezb.K(0.1f, i);
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, K, yxbVar);
        this.b.addView(imageView, h3f.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        r9f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = bm.M(100.0f);
        int i2 = cyb.X5;
        ShapeDrawable H = cyb.H(M, cyb.u0(i2, yxbVar));
        azb M2 = ezb.M(i2);
        frameLayout2.setBackground(H);
        ezb.j(frameLayout2, H, M2, null, yxbVar);
        frameLayout.addView(frameLayout2, h3f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAnimatedEmojiDrawable(new qm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(mf0Var, h3f.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        zu2.s(textView, i, yxbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        ezb.X(textView2, i, yxbVar);
        textView2.setTextSize(1, 14.0f);
        ps9.p(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i3 = cyb.U6;
        this.a0 = i3;
        o0(cyb.u0(i3, this.H0));
        dg9 dg9Var = this.j1;
        int i4 = this.s0;
        dg9Var.setPadding(i4, 0, i4, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(f73.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(bm.M(16.0f), bm.M(6.0f), bm.M(16.0f), bm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{cyb.p1(0.0f, cyb.u0(i3, this.H0)), cyb.u0(i3, this.H0), cyb.u0(i3, this.H0)}));
        FrameLayout.LayoutParams e = h3f.e(-1, -2, 80);
        int i5 = e.leftMargin;
        int i6 = this.s0;
        e.leftMargin = i5 + i6;
        e.rightMargin += i6;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = h3f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i7 = d.leftMargin;
        int i8 = this.s0;
        d.leftMargin = i7 + i8;
        d.rightMargin += i8;
        this.b.addView(frameLayout4, d);
        o61 i9 = j4c.i(24, yxbVar, context, true);
        this.W1 = i9;
        i9.setText(hi6.M0(T0() ? 2131754977 : 2131755002, null));
        i9.setOnClickListener(new c0(this, aiComposeTone, yxbVar, b));
        frameLayout3.addView(i9, h3f.e(-1, 48, rv7.D1));
        this.X1.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = bm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) hi6.M0(2131748497, null));
            qh6 qh6Var = new qh6(null, M, 0, null);
            qh6Var.f = bm.M(6.0f);
            qh6Var.h = 0.5f;
            qh6Var.n = true;
            spannableStringBuilder.setSpan(qh6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        return aiComposeTone == null ? "" : aiComposeTone.title;
    }

    @Override // wz0
    public final void G0(float f) {
        sz0 sz0Var = this.k1;
        vva titleTextView = sz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = sz0Var.getTranslationY() + bm.m;
        int height = sz0Var.getHeight() - bm.m;
        this.Q1.setTranslationY(((1.0f - f) * bm.M(28.0f)) + ((height - r3.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                uc ucVar = this.P1;
                if (i >= ucVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) ucVar.b.get(i);
                if ((aiComposeTone2 instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) aiComposeTone2).id == tL_aiComposeTone.id) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.c4) {
            this.W1.setText(hi6.M0(T0() ? 2131754977 : 2131755002, null));
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        rv7.f(this.a).n(this, rv7.c4);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            int u0 = cyb.u0(cyb.U6, this.H0);
            if (u0 != this.a2) {
                this.a2 = u0;
                o0(u0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{cyb.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        rv7.f(this.a).b(this, rv7.c4);
    }
}
