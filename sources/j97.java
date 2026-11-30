// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j97 extends nx0 {
    public boolean A1;
    public final ie0 l1;
    public final boolean m1;
    public final boolean n1;
    public final nx7 o1;
    public final EditTextBoldCursor p1;
    public final xs0 q1;
    public final d51 r1;
    public final in s1;
    public final oj t1;
    public final oj u1;
    public oj v1;
    public long w1;
    public int x1;
    public boolean y1;
    public final gn2[] z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j97(Context context, int i, long j, k97 k97Var, cv1 cv1Var, trb trbVar, int i2, ngc ngcVar) {
        super(1, trbVar, context, true);
        pj pjVar;
        long j2;
        this.w1 = -1L;
        this.z1 = new gn2[1];
        this.n1 = i2;
        this.E = true;
        this.Q0 = true;
        boolean z = gd2.z(i, 24, j);
        this.m1 = z;
        long f = ef7.s1(i).l4.e.f();
        pj pjVar2 = pj.a;
        this.t1 = oj.h(f, pjVar2);
        oj h = oj.h(r8.f.f(), pjVar2);
        this.u1 = h;
        if (z) {
            this.l1 = null;
        } else {
            ie0 ie0Var = new ie0(i, trbVar, context);
            this.l1 = ie0Var;
            ie0Var.setScaleX(0.6f);
            ie0Var.setScaleY(0.6f);
            ie0Var.setAlpha(0.0f);
            ie0Var.setEnabled(false);
            ie0Var.setClickable(false);
            this.c.addView(ie0Var, rwe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            c3f.a(ie0Var);
            ie0Var.setOnClickListener(new ky(context, trbVar, (byte) 1));
        }
        L(xrb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i3 = jl9.i(context, 0);
        linearLayout.addView(i3, rwe.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i4 = xrb.G6;
        vsb.X(textView, i4, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(xd6.M0(i2 == 0 ? 2131746797 : 2131746803, null));
        textView.setTypeface(hl.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        i3.addView(textView, rwe.q(-1, -1, 1.0f, lq7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i5 = xrb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView, i5, trbVar, mode);
        c3f.a(imageView);
        imageView.setOnClickListener(new uc5(this, (byte) 29));
        i3.addView(imageView, rwe.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.p1 = editTextBoldCursor;
        LinearLayout i6 = jl9.i(context, 1);
        linearLayout.addView(i6, rwe.l(1.0f, -1, -2));
        nx7 nx7Var = new nx7(context, null);
        this.o1 = nx7Var;
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(hl.M(42.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        vsb.X(editTextBoldCursor, i4, null);
        editTextBoldCursor.requestFocus();
        nx7Var.setLeftPadding(hl.M(28.0f));
        nx7Var.e(editTextBoldCursor);
        oj ojVar = k97Var.a;
        nx7Var.b(1.0f, ojVar != null && !ojVar.l() ? 1.0f : 0.0f, false);
        nx7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ts0(this, (byte) 14));
        nx7Var.addView(editTextBoldCursor, rwe.e(-1, -2, 48));
        i6.addView(nx7Var, rwe.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        nx7Var.addView(imageView2, rwe.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        in inVar = new in(context, false, false, false);
        this.s1 = inVar;
        int i7 = xrb.y6;
        vsb.U(inVar, i7, null);
        inVar.setTextSize(hl.M(13.0f));
        inVar.setGravity(5);
        nx7Var.addView(inVar, rwe.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        vsb.X(textView2, i7, null);
        textView2.setTextSize(1, 13.0f);
        i6.addView(textView2, rwe.t(-1, -2, 55, 33, 4, 33, 0));
        xs0 xs0Var = new xs0(context, (byte) 4);
        this.q1 = xs0Var;
        xs0Var.setCursorSize(hl.M(20.0f));
        xs0Var.setCursorWidth(1.5f);
        xs0Var.setTextSize(1, 17.0f);
        xs0Var.setMaxLines(1);
        xs0Var.setBackground(null);
        xs0Var.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        vsb.X(xs0Var, i4, null);
        xs0Var.setFocusable(false);
        xs0Var.setClickable(false);
        xs0Var.setEnabled(false);
        nx7 nx7Var2 = new nx7(context, null);
        nx7Var2.setText(xd6.M0(2131746795, null));
        nx7Var2.e(xs0Var);
        nx7Var2.addView(xs0Var, rwe.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        c3f.b(nx7Var2, 0.02f, 1.2f);
        nx7Var2.setOnClickListener(new dy4(this, context, trbVar, (byte) 9));
        i6.addView(nx7Var2, rwe.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        vsb.s(imageView3, i5, trbVar, mode);
        nx7Var2.addView(imageView3, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        vsb.X(textView3, i7, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) hl.T2(xd6.M0(2131746813, null)));
        spannableStringBuilder.append(' ');
        uv6.t(null, null, 2131746812, new Object[]{Long.valueOf(ef7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        i6.addView(textView3, rwe.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, rwe.r(-1, -2, 80));
        d51 i8 = irb.i(24, trbVar, context, true);
        this.r1 = i8;
        i8.setOnClickListener(new hg1(this, cv1Var, i, context, trbVar, j, ngcVar));
        if (i2 == 1) {
            i8.i(xd6.M0(2131746802, null), false, true);
        }
        linearLayout2.addView(i8, rwe.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(xd6.M0(2131746799, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (ojVar != null) {
            pjVar = pjVar2;
            if (ojVar.a == pjVar) {
                H0(oj.j(ojVar.b, pjVar), !ojVar.l(), true, false);
                j2 = k97Var.b;
                if (this.w1 != j2) {
                    this.w1 = j2;
                    xs0Var.setText(G0(j2));
                }
                F0(false);
                this.O = linearLayout;
                editTextBoldCursor.addTextChangedListener(new xj6(this, (byte) 1));
            }
        } else {
            pjVar = pjVar2;
        }
        H0(oj.j(0L, pjVar), false, true, false);
        j2 = k97Var.b;
        if (this.w1 != j2) {
        }
        F0(false);
        this.O = linearLayout;
        editTextBoldCursor.addTextChangedListener(new xj6(this, (byte) 1));
    }

    public static String G0(long j) {
        if (j <= 0) {
            return xd6.M0(2131746811, null);
        }
        String x = xd6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void E0() {
        boolean z = this.A1;
        ie0 ie0Var = this.l1;
        boolean z2 = z && !this.J && ie0Var != null && this.b.getY() > ((float) hl.M(32.0f));
        if (this.y1 != z2) {
            this.y1 = z2;
            if (ie0Var != null) {
                ie0Var.setEnabled(z2);
                ie0Var.setClickable(z2);
                tn8.s(ie0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void F0(boolean z) {
        boolean z2 = this.x1 == 0 && (this.v1.b >= 0 || this.w1 > 0);
        d51 d51Var = this.r1;
        if (d51Var.e0 != z2) {
            d51Var.setEnabled(z2);
            d51Var.setClickable(z2);
            if (z) {
                tn8.s(d51Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                d51Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void H0(oj ojVar, boolean z, boolean z2, boolean z3) {
        int i;
        oj ojVar2 = this.v1;
        int i2 = this.x1;
        this.x1 = 0;
        if (ojVar != null) {
            this.v1 = ojVar;
            i = 0;
        } else {
            ojVar = oj.j(0L, pj.a);
            this.v1 = ojVar;
            i = this.x1 | 1;
            this.x1 = i;
        }
        if (this.u1.b < ojVar.b) {
            this.x1 = i | 4;
        }
        if (!ojVar.l() && this.t1.b > this.v1.b) {
            this.x1 |= 2;
        }
        boolean z4 = z2 || ojVar2.b != this.v1.b;
        boolean z5 = z2 || i2 != this.x1;
        if (z5) {
            this.o1.a(this.x1 == 0 ? 0.0f : 1.0f);
            nx7 nx7Var = this.o1;
            int i3 = this.x1;
            if ((i3 & 4) != 0) {
                nx7Var.setText(xd6.a0(null, null, 2131744063, this.u1.g()));
            } else if ((i3 & 2) != 0) {
                nx7Var.setText(xd6.a0(null, null, 2131744062, this.t1.g()));
            } else {
                nx7Var.setText(xd6.M0(2131746796, null));
            }
        }
        if (z4 || z5) {
            d51 d51Var = this.r1;
            if (this.n1) {
                d51Var.i(xd6.M0(2131746802, null), z3, true);
            } else if (this.v1.l()) {
                d51Var.i(xd6.M0(2131746801, null), z3, true);
            } else {
                d51Var.i(h3b.Y0(false, xd6.a0(null, null, 2131746800, xd6.E(this.v1.a(), ',')), this.z1), z3, true);
            }
            F0(z3);
        }
        if (z4) {
            double d = ef7.s1(this.a).l4.B3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            di0.h();
            sb.append(di0.f("USD", 2, (long) (this.v1.c() * d * 100.0d), false));
            this.s1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.v1.b();
            this.p1.setText(b);
            this.p1.setSelection(b.length());
        }
    }

    @Override // nx0
    public final boolean U(float f, float f2) {
        ie0 ie0Var;
        if (!this.y1 || (ie0Var = this.l1) == null || f < ie0Var.getX() || f > ie0Var.getX() + ie0Var.getWidth() || f2 < ie0Var.getY() || f2 > ie0Var.getY() + ie0Var.getHeight()) {
            return super.U(f, f2);
        }
        return false;
    }

    @Override // nx0
    public final void e0(float f) {
        super.e0(f);
        E0();
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        hl.e3(new hb6(this, (byte) 27), 50L);
    }

    @Override // nx0
    public final void w() {
        this.A1 = true;
        E0();
    }
}
