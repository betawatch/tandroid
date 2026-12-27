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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b98 extends d01 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique k1;
    public final long l1;
    public final n9b m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final nj6 s1;
    public final TextView t1;
    public final y71 u1;
    public long v1;
    public int w1;
    public int x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b98(int i, long j, n9b n9bVar, bqd bqdVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, bqdVar, context, true);
        byte b = 1;
        this.w1 = 172800;
        this.a = i;
        this.k1 = tL_starGiftUnique;
        this.l1 = j;
        this.m1 = n9bVar;
        this.n1 = w88.j(tL_starGiftUnique);
        HashMap hashMap = e88.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = fqd.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout j3 = dd9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131749534, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(8388627);
        int i3 = fqd.A6;
        hrd.X(textView, i3, bqdVar);
        j3.addView(textView, hyg.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.K0);
        j3.addView(z0, hyg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(oo6.M0(2131749453, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(an.o());
        hrd.X(textView2, fqd.F6, bqdVar);
        z0.addView(textView2, hyg.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, hyg.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, hyg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = fqd.i6;
        editTextBoldCursor.setCursorColor(fqd.u0(i4, bqdVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(fqd.u0(fqd.B6, bqdVar));
        frameLayout.addView(editTextBoldCursor, hyg.d(-1, -1.0f, q28.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = fqd.s6;
        hrd.X(textView3, i5, bqdVar);
        frameLayout.addView(textView3, hyg.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        nj6 nj6Var = new nj6(context, bqdVar);
        this.s1 = nj6Var;
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setLinkTextColor(fqd.u0(i4, bqdVar));
        j3.addView(nj6Var, hyg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.K0);
        z02.setOrientation(0);
        z02.setGravity(16);
        j3.addView(z02, hyg.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        jl4.u(16.0f, 2131749578, 1, textView4, null);
        hrd.X(textView4, i3, bqdVar);
        TextView l = dd9.l(z02, textView4, hyg.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = l;
        l.setTextSize(1, 16.0f);
        l.setGravity(16);
        l.setCompoundDrawablePadding(an.M(4.0f));
        hrd.X(l, i4, bqdVar);
        z02.addView(l, hyg.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new y88(this, (byte) 0));
        TextView textView5 = new TextView(context);
        jl4.u(14.0f, 2131749462, 1, textView5, null);
        hrd.X(textView5, i5, bqdVar);
        j3.addView(textView5, hyg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        y71 g = uwb.g(24, bqdVar, context, true);
        this.u1 = g;
        g.setOnClickListener(new y88(this, b));
        j3.addView(g, hyg.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        ah0 ah0Var = new ah0(context, i, il.b, bqdVar);
        ah0Var.a();
        y4h.a(ah0Var);
        ah0Var.setOnClickListener(new o30((byte) 10));
        this.c.addView(ah0Var, hyg.d(-2, -2.0f, 49, 0.0f, (an.m / an.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new a98(this));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, bqd bqdVar) {
        LinearLayout j = dd9.j(context, 1);
        int M = an.M(16.0f);
        int i = fqd.X5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        j.setBackground(Z);
        hrd.j(j, Z, M2, null, bqdVar);
        return j;
    }

    public final void A0(long j) {
        int i;
        this.v1 = j;
        boolean z = false;
        this.x1 = 0;
        long j2 = this.p1;
        byte b = 2;
        if (j > j2) {
            this.x1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.o1) {
            this.x1 = i | 1;
        }
        if (j > 0 && j <= j2 && c.F(this.a).C() < j) {
            this.x1 |= 4;
        }
        hrd.X(this.q1, this.x1 == 0 ? fqd.A6 : fqd.k7, this.K0);
        double d = (j / 1.0E9d) * wp7.w1(this.a).r4.k.i;
        TextView textView = this.r1;
        vk0.h();
        textView.setText(vk0.f("USD", 2, (long) (d * 100.0d), false));
        il ilVar = il.b;
        String str = this.n1;
        nj6 nj6Var = this.s1;
        nj6Var.setOnClickListener(null);
        int i2 = this.x1;
        if ((i2 & 2) != 0) {
            nj6Var.setText(an.X2(oo6.a0(null, null, 2131749456, hl.j(this.p1, ilVar).o(2).d(), str)));
        } else if ((i2 & 1) != 0) {
            nj6Var.setText(an.X2(oo6.a0(null, null, 2131749454, hl.j(this.o1, ilVar).p().d(), str)));
        } else if ((i2 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.J2(oo6.M0(2131749450, null), true, an.M(2.6666667f), an.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(fqd.u0(fqd.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            nj6Var.setText(spannableStringBuilder);
            nj6Var.setOnClickListener(new y88(this, b));
        } else {
            nj6Var.setText(an.X2(oo6.a0(null, null, 2131749455, str)));
        }
        hrd.X(nj6Var, this.x1 == 0 ? fqd.s6 : fqd.k7, this.K0);
        this.u1.i(oo6.a0(null, null, 2131749470, hl.j(j, ilVar).b()), true, true);
        if (j > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        g09.t(this.u1.animate(), z ? 1.0f : 0.6f, 180L);
    }

    public final void B0(int i) {
        this.w1 = i;
        String G = oo6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        an.i3(new z88(this, (byte) 0), 50L);
    }
}
