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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f0 extends sz0 implements tw7 {
    public final TL_aicompose.AiComposeTone O1;
    public final uc P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final l61 W1;
    public jmc X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, k0c k0cVar) {
        super(context, null, false, false, 2, k0cVar);
        byte b = 0;
        this.Y1 = 0;
        uc S1 = pk7.u1(this.a).S1();
        this.P1 = S1;
        S1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[pk7.u1(this.a).n4.h0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = p0c.A6;
        r1c.s(imageView, i, k0cVar, PorterDuff.Mode.SRC_ATOP);
        tx9 d0 = p0c.d0(p0c.p1(0.1f, p0c.u0(i, this.H0)), 1, -1);
        n1c K = r1c.K(0.1f, i);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, K, k0cVar);
        this.b.addView(imageView, n6f.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        bdf.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = bm.M(100.0f);
        int i2 = p0c.X5;
        ShapeDrawable I = p0c.I(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        frameLayout2.setBackground(I);
        r1c.j(frameLayout2, I, M2, null, k0cVar);
        frameLayout.addView(frameLayout2, n6f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAnimatedEmojiDrawable(new qm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(mf0Var, n6f.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        xu2.s(textView, i, k0cVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        r1c.X(textView2, i, k0cVar);
        textView2.setTextSize(1, 14.0f);
        nu9.q(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i3 = p0c.U6;
        this.a0 = i3;
        p0(p0c.u0(i3, this.H0));
        bi9 bi9Var = this.j1;
        int i4 = this.s0;
        bi9Var.setPadding(i4, 0, i4, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.z1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(a73.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(bm.M(16.0f), bm.M(6.0f), bm.M(16.0f), bm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, p0c.u0(i3, this.H0)), p0c.u0(i3, this.H0), p0c.u0(i3, this.H0)}));
        FrameLayout.LayoutParams e = n6f.e(-1, -2, 80);
        int i5 = e.leftMargin;
        int i6 = this.s0;
        e.leftMargin = i5 + i6;
        e.rightMargin += i6;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = n6f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i7 = d.leftMargin;
        int i8 = this.s0;
        d.leftMargin = i7 + i8;
        d.rightMargin += i8;
        this.b.addView(frameLayout4, d);
        l61 i9 = m0c.i(24, k0cVar, context, true);
        this.W1 = i9;
        i9.setText(wi6.M0(U0() ? 2131754977 : 2131755002, null));
        i9.setOnClickListener(new c0(this, aiComposeTone, k0cVar, b));
        frameLayout3.addView(i9, n6f.e(-1, 48, xw7.D1));
        this.X1.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = bm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) wi6.M0(2131748448, null));
            fi6 fi6Var = new fi6(null, M, 0, null);
            fi6Var.f = bm.M(6.0f);
            fi6Var.h = 0.5f;
            fi6Var.n = true;
            spannableStringBuilder.setSpan(fi6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        return aiComposeTone == null ? "" : aiComposeTone.title;
    }

    @Override // sz0
    public final void H0(float f) {
        oz0 oz0Var = this.k1;
        xxa titleTextView = oz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = oz0Var.getTranslationY() + bm.m;
        int height = oz0Var.getHeight() - bm.m;
        this.Q1.setTranslationY(((1.0f - f) * bm.M(28.0f)) + ((height - r3.getHeight()) / 2.0f) + translationY);
    }

    public final boolean U0() {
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.f4) {
            this.W1.setText(wi6.M0(U0() ? 2131754977 : 2131755002, null));
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        xw7.f(this.a).n(this, xw7.f4);
    }

    @Override // ry0
    public final void l0() {
        try {
            super.l0();
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (u0 != this.a2) {
                this.a2 = u0;
                p0(u0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        xw7.f(this.a).b(this, xw7.f4);
    }
}
