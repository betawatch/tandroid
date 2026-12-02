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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class db7 extends ky0 {
    public final ff0 h1;
    public final boolean i1;
    public final boolean j1;
    public final iz7 k1;
    public final EditTextBoldCursor l1;
    public final vt0 m1;
    public final a61 n1;
    public final un o1;
    public final vj p1;
    public final vj q1;
    public vj r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final mo2[] v1;
    public boolean w1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public db7(Context context, int i, long j, eb7 eb7Var, bw1 bw1Var, stb stbVar, int i2, qic qicVar) {
        super(1, stbVar, context, true);
        wj wjVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new mo2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = ne2.z(i, 24, j);
        this.i1 = z;
        long f = zg7.s1(i).l4.e.f();
        wj wjVar2 = wj.a;
        this.p1 = vj.h(f, wjVar2);
        vj h = vj.h(r8.f.f(), wjVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            ff0 ff0Var = new ff0(i, stbVar, context);
            this.h1 = ff0Var;
            ff0Var.setScaleX(0.6f);
            ff0Var.setScaleY(0.6f);
            ff0Var.setAlpha(0.0f);
            ff0Var.setEnabled(false);
            ff0Var.setClickable(false);
            this.c.addView(ff0Var, tye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            e5f.a(ff0Var);
            ff0Var.setOnClickListener(new jz(context, stbVar, (byte) 1));
        }
        I(xtb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = dn9.j(context, 0);
        linearLayout.addView(j3, tye.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = xtb.G6;
        vub.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(pf6.M0(i2 == 0 ? 2131746792 : 2131746798, null));
        textView.setTypeface(ol.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, tye.q(-1, -1, 1.0f, es7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = xtb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.s(imageView, i4, stbVar, mode);
        e5f.a(imageView);
        imageView.setOnClickListener(new ne5(this, (byte) 29));
        j3.addView(imageView, tye.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout j4 = dn9.j(context, 1);
        linearLayout.addView(j4, tye.l(1.0f, -1, -2));
        iz7 iz7Var = new iz7(context, null);
        this.k1 = iz7Var;
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ol.M(42.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        vub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        iz7Var.setLeftPadding(ol.M(28.0f));
        iz7Var.e(editTextBoldCursor);
        vj vjVar = eb7Var.a;
        iz7Var.b(1.0f, vjVar != null && !vjVar.l() ? 1.0f : 0.0f, false);
        iz7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(this, (byte) 14));
        iz7Var.addView(editTextBoldCursor, tye.e(-1, -2, 48));
        j4.addView(iz7Var, tye.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        iz7Var.addView(imageView2, tye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        un unVar = new un(context, false, false, false);
        this.o1 = unVar;
        int i5 = xtb.y6;
        vub.U(unVar, i5, null);
        unVar.setTextSize(ol.M(13.0f));
        unVar.setGravity(5);
        iz7Var.addView(unVar, tye.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        vub.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, tye.t(-1, -2, 55, 33, 4, 33, 0));
        vt0 vt0Var = new vt0(context, (byte) 4);
        this.m1 = vt0Var;
        vt0Var.setCursorSize(ol.M(20.0f));
        vt0Var.setCursorWidth(1.5f);
        vt0Var.setTextSize(1, 17.0f);
        vt0Var.setMaxLines(1);
        vt0Var.setBackground(null);
        vt0Var.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        vub.X(vt0Var, i3, null);
        vt0Var.setFocusable(false);
        vt0Var.setClickable(false);
        vt0Var.setEnabled(false);
        iz7 iz7Var2 = new iz7(context, null);
        iz7Var2.setText(pf6.M0(2131746790, null));
        iz7Var2.e(vt0Var);
        iz7Var2.addView(vt0Var, tye.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        e5f.b(iz7Var2, 0.02f, 1.2f);
        iz7Var2.setOnClickListener(new uz4(this, context, stbVar, (byte) 9));
        j4.addView(iz7Var2, tye.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        vub.s(imageView3, i4, stbVar, mode);
        iz7Var2.addView(imageView3, tye.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        vub.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ol.T2(pf6.M0(2131746808, null)));
        spannableStringBuilder.append(' ');
        ny6.s(null, null, 2131746807, new Object[]{Long.valueOf(zg7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, tye.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, tye.r(-1, -2, 80));
        a61 i6 = utb.i(24, stbVar, context, true);
        this.n1 = i6;
        i6.setOnClickListener(new gh1(this, bw1Var, i, context, stbVar, j, qicVar));
        if (i2 == 1) {
            i6.i(pf6.M0(2131746797, null), false, true);
        }
        linearLayout2.addView(i6, tye.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(pf6.M0(2131746794, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (vjVar != null) {
            wjVar = wjVar2;
            if (vjVar.a == wjVar) {
                B0(vj.j(vjVar.b, wjVar), !vjVar.l(), true, false);
                j2 = eb7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    vt0Var.setText(A0(j2));
                }
                z0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new pl6(this, (byte) 1));
            }
        } else {
            wjVar = wjVar2;
        }
        B0(vj.j(0L, wjVar), false, true, false);
        j2 = eb7Var.b;
        if (this.s1 != j2) {
        }
        z0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new pl6(this, (byte) 1));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return pf6.M0(2131746806, null);
        }
        String x = pf6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(vj vjVar, boolean z, boolean z2, boolean z3) {
        int i;
        vj vjVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (vjVar != null) {
            this.r1 = vjVar;
            i = 0;
        } else {
            vjVar = vj.j(0L, wj.a);
            this.r1 = vjVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < vjVar.b) {
            this.t1 = i | 4;
        }
        if (!vjVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        boolean z4 = z2 || vjVar2.b != this.r1.b;
        boolean z5 = z2 || i2 != this.t1;
        if (z5) {
            this.k1.a(this.t1 == 0 ? 0.0f : 1.0f);
            iz7 iz7Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                iz7Var.setText(pf6.a0(null, null, 2131744057, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                iz7Var.setText(pf6.a0(null, null, 2131744056, this.p1.g()));
            } else {
                iz7Var.setText(pf6.M0(2131746791, null));
            }
        }
        if (z4 || z5) {
            a61 a61Var = this.n1;
            if (this.j1) {
                a61Var.i(pf6.M0(2131746797, null), z3, true);
            } else if (this.r1.l()) {
                a61Var.i(pf6.M0(2131746796, null), z3, true);
            } else {
                a61Var.i(f5b.Z0(false, pf6.a0(null, null, 2131746795, pf6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = zg7.s1(this.a).l4.B3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            aj0.h();
            sb.append(aj0.f("USD", 2, (long) (this.r1.c() * d * 100.0d), false));
            this.o1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.r1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // ky0
    public final boolean R(float f, float f2) {
        ff0 ff0Var;
        if (!this.u1 || (ff0Var = this.h1) == null || f < ff0Var.getX() || f > ff0Var.getX() + ff0Var.getWidth() || f2 < ff0Var.getY() || f2 > ff0Var.getY() + ff0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // ky0
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override // ky0
    public final void i0() {
        this.w1 = true;
        y0();
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        ol.e3(new qc6(this, (byte) 29), 50L);
    }

    public final void y0() {
        boolean z = this.w1;
        ff0 ff0Var = this.h1;
        boolean z2 = z && !this.I && ff0Var != null && this.b.getY() > ((float) ol.M(32.0f));
        if (this.u1 != z2) {
            this.u1 = z2;
            if (ff0Var != null) {
                ff0Var.setEnabled(z2);
                ff0Var.setClickable(z2);
                op8.s(ff0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2 = this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0);
        a61 a61Var = this.n1;
        if (a61Var.e0 != z2) {
            a61Var.setEnabled(z2);
            a61Var.setClickable(z2);
            if (z) {
                op8.s(a61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                a61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
