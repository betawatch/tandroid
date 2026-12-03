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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cb7 extends ky0 {
    public final ff0 h1;
    public final boolean i1;
    public final boolean j1;
    public final hz7 k1;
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
    public cb7(Context context, int i, long j, db7 db7Var, bw1 bw1Var, rtb rtbVar, int i2, pic picVar) {
        super(1, rtbVar, context, true);
        wj wjVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new mo2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = ne2.z(i, 24, j);
        this.i1 = z;
        long f = yg7.s1(i).l4.e.f();
        wj wjVar2 = wj.a;
        this.p1 = vj.h(f, wjVar2);
        vj h = vj.h(r8.f.f(), wjVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            ff0 ff0Var = new ff0(i, rtbVar, context);
            this.h1 = ff0Var;
            ff0Var.setScaleX(0.6f);
            ff0Var.setScaleY(0.6f);
            ff0Var.setAlpha(0.0f);
            ff0Var.setEnabled(false);
            ff0Var.setClickable(false);
            this.c.addView(ff0Var, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            d5f.a(ff0Var);
            ff0Var.setOnClickListener(new jz(context, rtbVar, (byte) 1));
        }
        I(wtb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = cn9.j(context, 0);
        linearLayout.addView(j3, sye.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = wtb.G6;
        uub.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(of6.M0(i2 == 0 ? 2131746792 : 2131746798, null));
        textView.setTypeface(ol.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, sye.q(-1, -1, 1.0f, ds7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = wtb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i4, rtbVar, mode);
        d5f.a(imageView);
        imageView.setOnClickListener(new me5(this, (byte) 29));
        j3.addView(imageView, sye.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout j4 = cn9.j(context, 1);
        linearLayout.addView(j4, sye.l(1.0f, -1, -2));
        hz7 hz7Var = new hz7(context, null);
        this.k1 = hz7Var;
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ol.M(42.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        uub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        hz7Var.setLeftPadding(ol.M(28.0f));
        hz7Var.e(editTextBoldCursor);
        vj vjVar = db7Var.a;
        hz7Var.b(1.0f, vjVar != null && !vjVar.l() ? 1.0f : 0.0f, false);
        hz7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(this, (byte) 14));
        hz7Var.addView(editTextBoldCursor, sye.e(-1, -2, 48));
        j4.addView(hz7Var, sye.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        hz7Var.addView(imageView2, sye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        un unVar = new un(context, false, false, false);
        this.o1 = unVar;
        int i5 = wtb.y6;
        uub.U(unVar, i5, null);
        unVar.setTextSize(ol.M(13.0f));
        unVar.setGravity(5);
        hz7Var.addView(unVar, sye.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        uub.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, sye.t(-1, -2, 55, 33, 4, 33, 0));
        vt0 vt0Var = new vt0(context, (byte) 4);
        this.m1 = vt0Var;
        vt0Var.setCursorSize(ol.M(20.0f));
        vt0Var.setCursorWidth(1.5f);
        vt0Var.setTextSize(1, 17.0f);
        vt0Var.setMaxLines(1);
        vt0Var.setBackground(null);
        vt0Var.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        uub.X(vt0Var, i3, null);
        vt0Var.setFocusable(false);
        vt0Var.setClickable(false);
        vt0Var.setEnabled(false);
        hz7 hz7Var2 = new hz7(context, null);
        hz7Var2.setText(of6.M0(2131746790, null));
        hz7Var2.e(vt0Var);
        hz7Var2.addView(vt0Var, sye.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        d5f.b(hz7Var2, 0.02f, 1.2f);
        hz7Var2.setOnClickListener(new tz4(this, context, rtbVar, (byte) 9));
        j4.addView(hz7Var2, sye.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        uub.s(imageView3, i4, rtbVar, mode);
        hz7Var2.addView(imageView3, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        uub.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ol.T2(of6.M0(2131746808, null)));
        spannableStringBuilder.append(' ');
        my6.s(null, null, 2131746807, new Object[]{Long.valueOf(yg7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, sye.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, sye.r(-1, -2, 80));
        a61 i6 = ttb.i(24, rtbVar, context, true);
        this.n1 = i6;
        i6.setOnClickListener(new gh1(this, bw1Var, i, context, rtbVar, j, picVar));
        if (i2 == 1) {
            i6.i(of6.M0(2131746797, null), false, true);
        }
        linearLayout2.addView(i6, sye.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(of6.M0(2131746794, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (vjVar != null) {
            wjVar = wjVar2;
            if (vjVar.a == wjVar) {
                B0(vj.j(vjVar.b, wjVar), !vjVar.l(), true, false);
                j2 = db7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    vt0Var.setText(A0(j2));
                }
                z0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new ol6(this, (byte) 1));
            }
        } else {
            wjVar = wjVar2;
        }
        B0(vj.j(0L, wjVar), false, true, false);
        j2 = db7Var.b;
        if (this.s1 != j2) {
        }
        z0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ol6(this, (byte) 1));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return of6.M0(2131746806, null);
        }
        String x = of6.x(j, true);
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
            hz7 hz7Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                hz7Var.setText(of6.a0(null, null, 2131744057, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                hz7Var.setText(of6.a0(null, null, 2131744056, this.p1.g()));
            } else {
                hz7Var.setText(of6.M0(2131746791, null));
            }
        }
        if (z4 || z5) {
            a61 a61Var = this.n1;
            if (this.j1) {
                a61Var.i(of6.M0(2131746797, null), z3, true);
            } else if (this.r1.l()) {
                a61Var.i(of6.M0(2131746796, null), z3, true);
            } else {
                a61Var.i(e5b.Z0(false, of6.a0(null, null, 2131746795, of6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = yg7.s1(this.a).l4.C3.i * 1.0E-5d;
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
        ol.e3(new pc6(this, (byte) 29), 50L);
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
                np8.s(ff0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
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
                np8.s(a61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                a61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
