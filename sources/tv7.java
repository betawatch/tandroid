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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tv7 extends my0 {
    public static final int[] z1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique l1;
    public final long m1;
    public final eua n1;
    public final String o1;
    public final long p1;
    public final long q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final n86 t1;
    public final TextView u1;
    public final c61 v1;
    public long w1;
    public int x1;
    public int y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv7(int i, long j, eua euaVar, wqb wqbVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, wqbVar, context, true);
        byte b = 1;
        this.x1 = 172800;
        this.a = i;
        this.l1 = tL_starGiftUnique;
        this.m1 = j;
        this.n1 = euaVar;
        this.o1 = nv7.i(tL_starGiftUnique);
        HashMap hashMap = av7.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.p1 = j2 <= 0 ? 1000000000L : j2;
        this.q1 = 1000000000000000L;
        this.Q0 = true;
        this.E = true;
        int i2 = brb.a7;
        u0(i2);
        L(i2);
        this.b0 = i2;
        LinearLayout j3 = mk9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131749599, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(8388627);
        int i3 = brb.G6;
        asb.X(textView, i3, wqbVar);
        j3.addView(textView, dve.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout E0 = E0(context, this.J0);
        j3.addView(E0, dve.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(nd6.M0(2131749521, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hm.o());
        asb.X(textView2, brb.L6, wqbVar);
        E0.addView(textView2, dve.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, dve.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, dve.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(hm.L(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = brb.o6;
        editTextBoldCursor.setCursorColor(brb.v0(i4, wqbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(brb.v0(brb.H6, wqbVar));
        frameLayout.addView(editTextBoldCursor, dve.d(-1, -1.0f, op7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = brb.y6;
        asb.X(textView3, i5, wqbVar);
        frameLayout.addView(textView3, dve.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        n86 n86Var = new n86(context, wqbVar);
        this.t1 = n86Var;
        n86Var.setTextSize(1, 14.0f);
        n86Var.setLinkTextColor(brb.v0(i4, wqbVar));
        j3.addView(n86Var, dve.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = E0(context, this.J0);
        E02.setOrientation(0);
        E02.setGravity(16);
        j3.addView(E02, dve.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        te4.u(16.0f, 2131749643, 1, textView4, null);
        asb.X(textView4, i3, wqbVar);
        TextView m = um8.m(E02, textView4, dve.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.u1 = m;
        m.setTextSize(1, 16.0f);
        m.setGravity(16);
        m.setCompoundDrawablePadding(hm.L(4.0f));
        asb.X(m, i4, wqbVar);
        E02.addView(m, dve.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new pv7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        te4.u(14.0f, 2131749530, 1, textView5, null);
        asb.X(textView5, i5, wqbVar);
        j3.addView(textView5, dve.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        c61 i6 = yqb.i(24, wqbVar, context, true);
        this.v1 = i6;
        i6.setOnClickListener(new pv7(this, b));
        j3.addView(i6, dve.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = j3;
        if0 if0Var = new if0(context, i, pk.b, wqbVar);
        if0Var.a();
        s1f.a(if0Var);
        if0Var.setOnClickListener(new x10((byte) 10));
        this.c.addView(if0Var, dve.d(-2, -2.0f, 49, 0.0f, (hm.m / hm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new sv7(this));
        G0(172800);
        F0(0L);
    }

    public static LinearLayout E0(Context context, wqb wqbVar) {
        LinearLayout j = mk9.j(context, 1);
        int L = hm.L(16.0f);
        int i = brb.d6;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        j.setBackground(b0);
        asb.j(j, b0, M, null, wqbVar);
        return j;
    }

    public final void F0(long j) {
        int i;
        this.w1 = j;
        boolean z = false;
        this.y1 = 0;
        long j2 = this.q1;
        byte b = 2;
        if (j > j2) {
            this.y1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.p1) {
            this.y1 = i | 1;
        }
        if (j > 0 && j <= j2 && c.C(this.a).z() < j) {
            this.y1 |= 4;
        }
        asb.X(this.r1, this.y1 == 0 ? brb.G6 : brb.q7, this.J0);
        double d = (j / 1.0E9d) * ye7.t1(this.a).m4.k.i;
        TextView textView = this.s1;
        dj0.h();
        textView.setText(dj0.f("USD", 2, (long) (d * 100.0d), false));
        pk pkVar = pk.b;
        String str = this.o1;
        n86 n86Var = this.t1;
        n86Var.setOnClickListener(null);
        int i2 = this.y1;
        if ((i2 & 2) != 0) {
            n86Var.setText(hm.S2(nd6.a0(null, null, 2131749524, ok.j(this.q1, pkVar).o(2).d(), str)));
        } else if ((i2 & 1) != 0) {
            n86Var.setText(hm.S2(nd6.a0(null, null, 2131749522, ok.j(this.p1, pkVar).p().d(), str)));
        } else if ((i2 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.E2(nd6.M0(2131749518, null), true, hm.L(2.6666667f), hm.L(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(brb.v0(brb.o6, this.J0)), indexOf, spannableStringBuilder.length(), 33);
            }
            n86Var.setText(spannableStringBuilder);
            n86Var.setOnClickListener(new pv7(this, b));
        } else {
            n86Var.setText(hm.S2(nd6.a0(null, null, 2131749523, str)));
        }
        asb.X(n86Var, this.y1 == 0 ? brb.y6 : brb.q7, this.J0);
        this.v1.i(nd6.a0(null, null, 2131749538, ok.j(j, pkVar).b()), true, true);
        if (j > 0 && this.y1 == 0) {
            z = true;
        }
        this.v1.setEnabled(z);
        this.v1.setClickable(z);
        um8.s(this.v1.animate(), z ? 1.0f : 0.6f, 180L);
    }

    public final void G0(int i) {
        this.x1 = i;
        String G = nd6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.u1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.o6, this.J0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        super.show();
        hm.d3(new qv7(this, (byte) 0), 50L);
    }
}
