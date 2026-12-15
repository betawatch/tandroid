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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ld7 extends vy0 {
    public final rf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final t28 k1;
    public final EditTextBoldCursor l1;
    public final gu0 m1;
    public final o61 n1;
    public final jo o1;
    public final ik p1;
    public final ik q1;
    public ik r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final ip2[] v1;
    public boolean w1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ld7(Context context, int i, long j, md7 md7Var, gw1 gw1Var, rxb rxbVar, int i2, qmc qmcVar) {
        super(1, rxbVar, context, true);
        jk jkVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new ip2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = bf2.z(i, 24, j);
        this.i1 = z;
        long f = ij7.s1(i).n4.e.f();
        jk jkVar2 = jk.a;
        this.p1 = ik.h(f, jkVar2);
        ik h = ik.h(r8.f.f(), jkVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            rf0 rf0Var = new rf0(i, rxbVar, context);
            this.h1 = rf0Var;
            rf0Var.setScaleX(0.6f);
            rf0Var.setScaleY(0.6f);
            rf0Var.setAlpha(0.0f);
            rf0Var.setEnabled(false);
            rf0Var.setClickable(false);
            this.c.addView(rf0Var, x2f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            h9f.a(rf0Var);
            rf0Var.setOnClickListener(new vz(context, rxbVar, (byte) 1));
        }
        I(vxb.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i3 = ms9.i(context, 0);
        linearLayout.addView(i3, x2f.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i4 = vxb.A6;
        xyb.X(textView, i4, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(fi6.M0(i2 == 0 ? 2131746720 : 2131746726, null));
        textView.setTypeface(bm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        i3.addView(textView, x2f.q(-1, -1, 1.0f, ov7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i5 = vxb.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        xyb.s(imageView, i5, rxbVar, mode);
        h9f.a(imageView);
        imageView.setOnClickListener(new zb7(this, (byte) 2));
        i3.addView(imageView, x2f.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout i6 = ms9.i(context, 1);
        linearLayout.addView(i6, x2f.l(1.0f, -1, -2));
        t28 t28Var = new t28(context, null);
        this.k1 = t28Var;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(42.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        xyb.X(editTextBoldCursor, i4, null);
        editTextBoldCursor.requestFocus();
        t28Var.setLeftPadding(bm.M(28.0f));
        t28Var.e(editTextBoldCursor);
        ik ikVar = md7Var.a;
        t28Var.b(1.0f, ikVar != null && !ikVar.l() ? 1.0f : 0.0f, false);
        t28Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 14));
        t28Var.addView(editTextBoldCursor, x2f.e(-1, -2, 48));
        i6.addView(t28Var, x2f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        t28Var.addView(imageView2, x2f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.o1 = joVar;
        int i7 = vxb.s6;
        xyb.U(joVar, i7, null);
        joVar.setTextSize(bm.M(13.0f));
        joVar.setGravity(5);
        t28Var.addView(joVar, x2f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        xyb.X(textView2, i7, null);
        textView2.setTextSize(1, 13.0f);
        i6.addView(textView2, x2f.t(-1, -2, 55, 33, 4, 33, 0));
        gu0 gu0Var = new gu0(context, (byte) 4);
        this.m1 = gu0Var;
        gu0Var.setCursorSize(bm.M(20.0f));
        gu0Var.setCursorWidth(1.5f);
        gu0Var.setTextSize(1, 17.0f);
        gu0Var.setMaxLines(1);
        gu0Var.setBackground(null);
        gu0Var.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        xyb.X(gu0Var, i4, null);
        gu0Var.setFocusable(false);
        gu0Var.setClickable(false);
        gu0Var.setEnabled(false);
        t28 t28Var2 = new t28(context, null);
        t28Var2.setText(fi6.M0(2131746718, null));
        t28Var2.e(gu0Var);
        t28Var2.addView(gu0Var, x2f.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        h9f.b(t28Var2, 0.02f, 1.2f);
        t28Var2.setOnClickListener(new rx4(this, context, rxbVar, (byte) 10));
        i6.addView(t28Var2, x2f.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        xyb.s(imageView3, i5, rxbVar, mode);
        t28Var2.addView(imageView3, x2f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        xyb.X(textView3, i7, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131746736, null)));
        spannableStringBuilder.append(' ');
        a37.s(null, null, 2131746735, new Object[]{Long.valueOf(ij7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        i6.addView(textView3, x2f.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, x2f.r(-1, -2, 80));
        o61 i8 = c4c.i(24, rxbVar, context, true);
        this.n1 = i8;
        i8.setOnClickListener(new rh1(this, gw1Var, i, context, rxbVar, j, qmcVar));
        if (i2 == 1) {
            i8.i(fi6.M0(2131746725, null), false, true);
        }
        linearLayout2.addView(i8, x2f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(fi6.M0(2131746722, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (ikVar != null) {
            jkVar = jkVar2;
            if (ikVar.a == jkVar) {
                B0(ik.j(ikVar.b, jkVar), !ikVar.l(), true, false);
                j2 = md7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    gu0Var.setText(A0(j2));
                }
                z0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new nm6(this, (byte) 3));
            }
        } else {
            jkVar = jkVar2;
        }
        B0(ik.j(0L, jkVar), false, true, false);
        j2 = md7Var.b;
        if (this.s1 != j2) {
        }
        z0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new nm6(this, (byte) 3));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return fi6.M0(2131746734, null);
        }
        String x = fi6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(ik ikVar, boolean z, boolean z2, boolean z3) {
        int i;
        ik ikVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (ikVar != null) {
            this.r1 = ikVar;
            i = 0;
        } else {
            ikVar = ik.j(0L, jk.a);
            this.r1 = ikVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < ikVar.b) {
            this.t1 = i | 4;
        }
        if (!ikVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        boolean z4 = z2 || ikVar2.b != this.r1.b;
        boolean z5 = z2 || i2 != this.t1;
        if (z5) {
            this.k1.a(this.t1 == 0 ? 0.0f : 1.0f);
            t28 t28Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                t28Var.setText(fi6.a0(null, null, 2131743974, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                t28Var.setText(fi6.a0(null, null, 2131743973, this.p1.g()));
            } else {
                t28Var.setText(fi6.M0(2131746719, null));
            }
        }
        if (z4 || z5) {
            o61 o61Var = this.n1;
            if (this.j1) {
                o61Var.i(fi6.M0(2131746725, null), z3, true);
            } else if (this.r1.l()) {
                o61Var.i(fi6.M0(2131746724, null), z3, true);
            } else {
                o61Var.i(g9b.a1(false, fi6.a0(null, null, 2131746723, fi6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = ij7.s1(this.a).n4.B3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.r1.c() * d * 100.0d), false));
            this.o1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.r1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // vy0
    public final boolean R(float f, float f2) {
        rf0 rf0Var;
        if (!this.u1 || (rf0Var = this.h1) == null || f < rf0Var.getX() || f > rf0Var.getX() + rf0Var.getWidth() || f2 < rf0Var.getY() || f2 > rf0Var.getY() + rf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // vy0
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override // vy0
    public final void i0() {
        this.w1 = true;
        y0();
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        bm.g3(new z97(this, (byte) 3), 50L);
    }

    public final void y0() {
        boolean z = this.w1;
        rf0 rf0Var = this.h1;
        boolean z2 = z && !this.I && rf0Var != null && this.b.getY() > ((float) bm.M(32.0f));
        if (this.u1 != z2) {
            this.u1 = z2;
            if (rf0Var != null) {
                rf0Var.setEnabled(z2);
                rf0Var.setClickable(z2);
                zs8.t(rf0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2 = this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0);
        o61 o61Var = this.n1;
        if (o61Var.e0 != z2) {
            o61Var.setEnabled(z2);
            o61Var.setClickable(z2);
            if (z) {
                zs8.t(o61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                o61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
