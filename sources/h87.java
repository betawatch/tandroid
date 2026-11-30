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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h87 extends nx0 {
    public boolean A1;
    public final ie0 l1;
    public final boolean m1;
    public final boolean n1;
    public final hw7 o1;
    public final EditTextBoldCursor p1;
    public final xs0 q1;
    public final d51 r1;
    public final hn s1;
    public final nj t1;
    public final nj u1;
    public nj v1;
    public long w1;
    public int x1;
    public boolean y1;
    public final fn2[] z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h87(Context context, int i, long j, i87 i87Var, cv1 cv1Var, kqb kqbVar, int i2, gfc gfcVar) {
        super(1, kqbVar, context, true);
        oj ojVar;
        long j2;
        this.w1 = -1L;
        this.z1 = new fn2[1];
        this.n1 = i2;
        this.E = true;
        this.Q0 = true;
        boolean z = fd2.z(i, 24, j);
        this.m1 = z;
        long f = ce7.s1(i).l4.e.f();
        oj ojVar2 = oj.a;
        this.t1 = nj.h(f, ojVar2);
        nj h = nj.h(r8.f.f(), ojVar2);
        this.u1 = h;
        if (z) {
            this.l1 = null;
        } else {
            ie0 ie0Var = new ie0(i, kqbVar, context);
            this.l1 = ie0Var;
            ie0Var.setScaleX(0.6f);
            ie0Var.setScaleY(0.6f);
            ie0Var.setAlpha(0.0f);
            ie0Var.setEnabled(false);
            ie0Var.setClickable(false);
            this.c.addView(ie0Var, que.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            g1f.a(ie0Var);
            ie0Var.setOnClickListener(new ky(context, kqbVar, (byte) 1));
        }
        L(pqb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = ck9.j(context, 0);
        linearLayout.addView(j3, que.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = pqb.G6;
        nrb.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(sc6.M0(i2 == 0 ? 2131746797 : 2131746803, null));
        textView.setTypeface(gl.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, que.q(-1, -1, 1.0f, ep7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = pqb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView, i4, kqbVar, mode);
        g1f.a(imageView);
        imageView.setOnClickListener(new qb5(this, (byte) 29));
        j3.addView(imageView, que.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.p1 = editTextBoldCursor;
        LinearLayout j4 = ck9.j(context, 1);
        linearLayout.addView(j4, que.l(1.0f, -1, -2));
        hw7 hw7Var = new hw7(context, null);
        this.o1 = hw7Var;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(42.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        nrb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        hw7Var.setLeftPadding(gl.M(28.0f));
        hw7Var.e(editTextBoldCursor);
        nj njVar = i87Var.a;
        hw7Var.b(1.0f, njVar != null && !njVar.l() ? 1.0f : 0.0f, false);
        hw7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ts0(this, (byte) 14));
        hw7Var.addView(editTextBoldCursor, que.e(-1, -2, 48));
        j4.addView(hw7Var, que.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        hw7Var.addView(imageView2, que.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.s1 = hnVar;
        int i5 = pqb.y6;
        nrb.U(hnVar, i5, null);
        hnVar.setTextSize(gl.M(13.0f));
        hnVar.setGravity(5);
        hw7Var.addView(hnVar, que.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        nrb.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, que.t(-1, -2, 55, 33, 4, 33, 0));
        xs0 xs0Var = new xs0(context, (byte) 4);
        this.q1 = xs0Var;
        xs0Var.setCursorSize(gl.M(20.0f));
        xs0Var.setCursorWidth(1.5f);
        xs0Var.setTextSize(1, 17.0f);
        xs0Var.setMaxLines(1);
        xs0Var.setBackground(null);
        xs0Var.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        nrb.X(xs0Var, i3, null);
        xs0Var.setFocusable(false);
        xs0Var.setClickable(false);
        xs0Var.setEnabled(false);
        hw7 hw7Var2 = new hw7(context, null);
        hw7Var2.setText(sc6.M0(2131746795, null));
        hw7Var2.e(xs0Var);
        hw7Var2.addView(xs0Var, que.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        g1f.b(hw7Var2, 0.02f, 1.2f);
        hw7Var2.setOnClickListener(new ix4(this, context, kqbVar, (byte) 9));
        j4.addView(hw7Var2, que.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        nrb.s(imageView3, i4, kqbVar, mode);
        hw7Var2.addView(imageView3, que.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        nrb.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) gl.T2(sc6.M0(2131746813, null)));
        spannableStringBuilder.append(' ');
        uv6.s(null, null, 2131746812, new Object[]{Long.valueOf(ce7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, que.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, que.r(-1, -2, 80));
        d51 i6 = mqb.i(24, kqbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new hg1(this, cv1Var, i, context, kqbVar, j, gfcVar));
        if (i2 == 1) {
            i6.i(sc6.M0(2131746802, null), false, true);
        }
        linearLayout2.addView(i6, que.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(sc6.M0(2131746799, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (njVar != null) {
            ojVar = ojVar2;
            if (njVar.a == ojVar) {
                H0(nj.j(njVar.b, ojVar), !njVar.l(), true, false);
                j2 = i87Var.b;
                if (this.w1 != j2) {
                    this.w1 = j2;
                    xs0Var.setText(G0(j2));
                }
                F0(false);
                this.O = linearLayout;
                editTextBoldCursor.addTextChangedListener(new si6(this, (byte) 1));
            }
        } else {
            ojVar = ojVar2;
        }
        H0(nj.j(0L, ojVar), false, true, false);
        j2 = i87Var.b;
        if (this.w1 != j2) {
        }
        F0(false);
        this.O = linearLayout;
        editTextBoldCursor.addTextChangedListener(new si6(this, (byte) 1));
    }

    public static String G0(long j) {
        if (j <= 0) {
            return sc6.M0(2131746811, null);
        }
        String x = sc6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void E0() {
        boolean z = this.A1;
        ie0 ie0Var = this.l1;
        boolean z2 = z && !this.J && ie0Var != null && this.b.getY() > ((float) gl.M(32.0f));
        if (this.y1 != z2) {
            this.y1 = z2;
            if (ie0Var != null) {
                ie0Var.setEnabled(z2);
                ie0Var.setClickable(z2);
                km8.s(ie0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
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
                km8.s(d51Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                d51Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void H0(nj njVar, boolean z, boolean z2, boolean z3) {
        int i;
        nj njVar2 = this.v1;
        int i2 = this.x1;
        this.x1 = 0;
        if (njVar != null) {
            this.v1 = njVar;
            i = 0;
        } else {
            njVar = nj.j(0L, oj.a);
            this.v1 = njVar;
            i = this.x1 | 1;
            this.x1 = i;
        }
        if (this.u1.b < njVar.b) {
            this.x1 = i | 4;
        }
        if (!njVar.l() && this.t1.b > this.v1.b) {
            this.x1 |= 2;
        }
        boolean z4 = z2 || njVar2.b != this.v1.b;
        boolean z5 = z2 || i2 != this.x1;
        if (z5) {
            this.o1.a(this.x1 == 0 ? 0.0f : 1.0f);
            hw7 hw7Var = this.o1;
            int i3 = this.x1;
            if ((i3 & 4) != 0) {
                hw7Var.setText(sc6.a0(null, null, 2131744063, this.u1.g()));
            } else if ((i3 & 2) != 0) {
                hw7Var.setText(sc6.a0(null, null, 2131744062, this.t1.g()));
            } else {
                hw7Var.setText(sc6.M0(2131746796, null));
            }
        }
        if (z4 || z5) {
            d51 d51Var = this.r1;
            if (this.n1) {
                d51Var.i(sc6.M0(2131746802, null), z3, true);
            } else if (this.v1.l()) {
                d51Var.i(sc6.M0(2131746801, null), z3, true);
            } else {
                d51Var.i(b2b.Y0(false, sc6.a0(null, null, 2131746800, sc6.E(this.v1.a(), ',')), this.z1), z3, true);
            }
            F0(z3);
        }
        if (z4) {
            double d = ce7.s1(this.a).l4.A3.i * 1.0E-5d;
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
    public final void d0(float f) {
        super.d0(f);
        E0();
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        gl.e3(new gb6(this, (byte) 26), 50L);
    }

    @Override // nx0
    public final void x() {
        this.A1 = true;
        E0();
    }
}
