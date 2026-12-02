// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class my7 extends ky0 {
    public static final int[] v1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique h1;
    public final long i1;
    public final bxa j1;
    public final String k1;
    public final long l1;
    public final long m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final na6 p1;
    public final TextView q1;
    public final a61 r1;
    public long s1;
    public int t1;
    public int u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my7(int i, long j, bxa bxaVar, stb stbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, stbVar, context, true);
        byte b = 1;
        this.t1 = 172800;
        this.a = i;
        this.h1 = tL_starGiftUnique;
        this.i1 = j;
        this.j1 = bxaVar;
        this.k1 = gy7.i(tL_starGiftUnique);
        HashMap hashMap = tx7.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.l1 = j2 <= 0 ? 1000000000L : j2;
        this.m1 = 1000000000000000L;
        this.O0 = true;
        this.y = true;
        int i2 = xtb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout j3 = dn9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(8388627);
        int i3 = xtb.G6;
        vub.X(textView, i3, stbVar);
        j3.addView(textView, tye.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = y0(context, this.H0);
        j3.addView(y0, tye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(pf6.M0(2131749545, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        vub.X(textView2, xtb.L6, stbVar);
        y0.addView(textView2, tye.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, tye.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, tye.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ol.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = xtb.o6;
        editTextBoldCursor.setCursorColor(xtb.v0(i4, stbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(xtb.v0(xtb.H6, stbVar));
        frameLayout.addView(editTextBoldCursor, tye.d(-1, -1.0f, es7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = xtb.y6;
        vub.X(textView3, i5, stbVar);
        frameLayout.addView(textView3, tye.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        na6 na6Var = new na6(context, stbVar);
        this.p1 = na6Var;
        na6Var.setTextSize(1, 14.0f);
        na6Var.setLinkTextColor(xtb.v0(i4, stbVar));
        j3.addView(na6Var, tye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = y0(context, this.H0);
        y02.setOrientation(0);
        y02.setGravity(16);
        j3.addView(y02, tye.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        jg4.u(16.0f, 2131749667, 1, textView4, null);
        vub.X(textView4, i3, stbVar);
        TextView m = op8.m(y02, textView4, tye.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.q1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(ol.M(4.0f));
        vub.X(m, i4, stbVar);
        y02.addView(m, tye.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new iy7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        jg4.u(14.0f, 2131749554, 1, textView5, null);
        vub.X(textView5, i5, stbVar);
        j3.addView(textView5, tye.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        a61 i6 = utb.i(24, stbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new iy7(this, b));
        j3.addView(i6, tye.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j3;
        ff0 ff0Var = new ff0(context, i, wj.b, stbVar);
        ff0Var.a();
        e5f.a(ff0Var);
        ff0Var.setOnClickListener(new v10((byte) 10));
        this.c.addView(ff0Var, tye.d(-2, -2.0f, 49, 0.0f, (ol.m / ol.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ly7(this));
        A0(172800);
        z0(0L);
    }

    public static LinearLayout y0(Context context, stb stbVar) {
        LinearLayout j = dn9.j(context, 1);
        int M = ol.M(16.0f);
        int i = xtb.d6;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        j.setBackground(b0);
        vub.j(j, b0, M2, null, stbVar);
        return j;
    }

    public final void A0(int i) {
        this.t1 = i;
        String G = pf6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.q1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.o6, this.H0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        ol.e3(new jy7(this, (byte) 0), 50L);
    }

    public final void z0(long j) {
        int i;
        this.s1 = j;
        boolean z = false;
        this.u1 = 0;
        long j2 = this.m1;
        byte b = 2;
        if (j > j2) {
            this.u1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.l1) {
            this.u1 = i | 1;
        }
        if (j > 0 && j <= j2 && c.D(this.a).A() < j) {
            this.u1 |= 4;
        }
        vub.X(this.n1, this.u1 == 0 ? xtb.G6 : xtb.q7, this.H0);
        double d = (j / 1.0E9d) * zg7.s1(this.a).l4.k.i;
        TextView textView = this.o1;
        aj0.h();
        textView.setText(aj0.f("USD", 2, (long) (d * 100.0d), false));
        wj wjVar = wj.b;
        String str = this.k1;
        na6 na6Var = this.p1;
        na6Var.setOnClickListener(null);
        int i2 = this.u1;
        if ((i2 & 2) != 0) {
            na6Var.setText(ol.T2(pf6.a0(null, null, 2131749548, vj.j(this.m1, wjVar).o(2).d(), str)));
        } else if ((i2 & 1) != 0) {
            na6Var.setText(ol.T2(pf6.a0(null, null, 2131749546, vj.j(this.l1, wjVar).p().d(), str)));
        } else if ((i2 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ol.F2(pf6.M0(2131749542, null), true, ol.M(2.6666667f), ol.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(xtb.v0(xtb.o6, this.H0)), indexOf, spannableStringBuilder.length(), 33);
            }
            na6Var.setText(spannableStringBuilder);
            na6Var.setOnClickListener(new iy7(this, b));
        } else {
            na6Var.setText(ol.T2(pf6.a0(null, null, 2131749547, str)));
        }
        vub.X(na6Var, this.u1 == 0 ? xtb.y6 : xtb.q7, this.H0);
        this.r1.i(pf6.a0(null, null, 2131749562, vj.j(j, wjVar).b()), true, true);
        if (j > 0 && this.u1 == 0) {
            z = true;
        }
        this.r1.setEnabled(z);
        this.r1.setClickable(z);
        op8.s(this.r1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
