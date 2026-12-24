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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class se7 extends ry0 {
    public final rf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final n48 k1;
    public final EditTextBoldCursor l1;
    public final cu0 m1;
    public final l61 n1;
    public final jo o1;
    public final ik p1;
    public final ik q1;
    public ik r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final gp2[] v1;
    public boolean w1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public se7(Context context, int i, long j, te7 te7Var, zv1 zv1Var, k0c k0cVar, int i2, cqc cqcVar) {
        super(1, k0cVar, context, true);
        jk jkVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new gp2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = bf2.z(i, 24, j);
        this.i1 = z;
        long f = pk7.u1(i).n4.e.f();
        jk jkVar2 = jk.a;
        this.p1 = ik.h(f, jkVar2);
        ik h = ik.h(r8.f.f(), jkVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            rf0 rf0Var = new rf0(i, k0cVar, context);
            this.h1 = rf0Var;
            rf0Var.setScaleX(0.6f);
            rf0Var.setScaleY(0.6f);
            rf0Var.setAlpha(0.0f);
            rf0Var.setEnabled(false);
            rf0Var.setClickable(false);
            this.c.addView(rf0Var, o6f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            cdf.a(rf0Var);
            rf0Var.setOnClickListener(new wz(context, k0cVar, (byte) 1));
        }
        H(p0c.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i3 = nu9.i(context, 0);
        linearLayout.addView(i3, o6f.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i4 = p0c.A6;
        r1c.X(textView, i4, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(wi6.M0(i2 == 0 ? 2131746670 : 2131746676, null));
        textView.setTypeface(bm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        i3.addView(textView, o6f.q(-1, -1, 1.0f, xw7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i5 = p0c.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView, i5, k0cVar, mode);
        cdf.a(imageView);
        imageView.setOnClickListener(new v17(this, (byte) 3));
        i3.addView(imageView, o6f.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout i6 = nu9.i(context, 1);
        linearLayout.addView(i6, o6f.l(1.0f, -1, -2));
        n48 n48Var = new n48(context, null);
        this.k1 = n48Var;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(42.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        r1c.X(editTextBoldCursor, i4, null);
        editTextBoldCursor.requestFocus();
        n48Var.setLeftPadding(bm.M(28.0f));
        n48Var.e(editTextBoldCursor);
        ik ikVar = te7Var.a;
        n48Var.b(1.0f, ikVar != null && !ikVar.l() ? 1.0f : 0.0f, false);
        n48Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new yt0(this, (byte) 14));
        n48Var.addView(editTextBoldCursor, o6f.e(-1, -2, 48));
        i6.addView(n48Var, o6f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        n48Var.addView(imageView2, o6f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.o1 = joVar;
        int i7 = p0c.s6;
        r1c.U(joVar, i7, null);
        joVar.setTextSize(bm.M(13.0f));
        joVar.setGravity(5);
        n48Var.addView(joVar, o6f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        r1c.X(textView2, i7, null);
        textView2.setTextSize(1, 13.0f);
        i6.addView(textView2, o6f.t(-1, -2, 55, 33, 4, 33, 0));
        cu0 cu0Var = new cu0(context, (byte) 4);
        this.m1 = cu0Var;
        cu0Var.setCursorSize(bm.M(20.0f));
        cu0Var.setCursorWidth(1.5f);
        cu0Var.setTextSize(1, 17.0f);
        cu0Var.setMaxLines(1);
        cu0Var.setBackground(null);
        cu0Var.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        r1c.X(cu0Var, i4, null);
        cu0Var.setFocusable(false);
        cu0Var.setClickable(false);
        cu0Var.setEnabled(false);
        n48 n48Var2 = new n48(context, null);
        n48Var2.setText(wi6.M0(2131746668, null));
        n48Var2.e(cu0Var);
        n48Var2.addView(cu0Var, o6f.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        cdf.b(n48Var2, 0.02f, 1.2f);
        n48Var2.setOnClickListener(new p25(this, context, k0cVar, (byte) 9));
        i6.addView(n48Var2, o6f.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        r1c.s(imageView3, i5, k0cVar, mode);
        n48Var2.addView(imageView3, o6f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        r1c.X(textView3, i7, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131746686, null)));
        spannableStringBuilder.append(' ');
        j47.s(null, null, 2131746685, new Object[]{Long.valueOf(pk7.u1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        i6.addView(textView3, o6f.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, o6f.r(-1, -2, 80));
        l61 i8 = m0c.i(24, k0cVar, context, true);
        this.n1 = i8;
        i8.setOnClickListener(new oh1(this, zv1Var, i, context, k0cVar, j, cqcVar));
        if (i2 == 1) {
            i8.i(wi6.M0(2131746675, null), false, true);
        }
        linearLayout2.addView(i8, o6f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(wi6.M0(2131746672, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (ikVar != null) {
            jkVar = jkVar2;
            if (ikVar.a == jkVar) {
                C0(ik.j(ikVar.b, jkVar), !ikVar.l(), true, false);
                j2 = te7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    cu0Var.setText(B0(j2));
                }
                A0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new fn6(this, (byte) 3));
            }
        } else {
            jkVar = jkVar2;
        }
        C0(ik.j(0L, jkVar), false, true, false);
        j2 = te7Var.b;
        if (this.s1 != j2) {
        }
        A0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new fn6(this, (byte) 3));
    }

    public static String B0(long j) {
        if (j <= 0) {
            return wi6.M0(2131746684, null);
        }
        String x = wi6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void A0(boolean z) {
        boolean z2 = this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0);
        l61 l61Var = this.n1;
        if (l61Var.e0 != z2) {
            l61Var.setEnabled(z2);
            l61Var.setClickable(z2);
            if (z) {
                vu8.t(l61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                l61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void C0(ik ikVar, boolean z, boolean z2, boolean z3) {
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
            n48 n48Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                n48Var.setText(wi6.a0(null, null, 2131743895, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                n48Var.setText(wi6.a0(null, null, 2131743894, this.p1.g()));
            } else {
                n48Var.setText(wi6.M0(2131746669, null));
            }
        }
        if (z4 || z5) {
            l61 l61Var = this.n1;
            if (this.j1) {
                l61Var.i(wi6.M0(2131746675, null), z3, true);
            } else if (this.r1.l()) {
                l61Var.i(wi6.M0(2131746674, null), z3, true);
            } else {
                l61Var.i(fbb.a1(false, wi6.a0(null, null, 2131746673, wi6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            double d = pk7.u1(this.a).n4.H3.i * 1.0E-5d;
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

    @Override // ry0
    public final boolean R(float f, float f2) {
        rf0 rf0Var;
        if (!this.u1 || (rf0Var = this.h1) == null || f < rf0Var.getX() || f > rf0Var.getX() + rf0Var.getWidth() || f2 < rf0Var.getY() || f2 > rf0Var.getY() + rf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // ry0
    public final void a0(float f) {
        super.a0(f);
        z0();
    }

    @Override // ry0
    public final void i0() {
        this.w1 = true;
        z0();
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        bm.h3(new hb7(this, (byte) 3), 50L);
    }

    public final void z0() {
        boolean z = this.w1;
        rf0 rf0Var = this.h1;
        boolean z2 = z && !this.I && rf0Var != null && this.b.getY() > ((float) bm.M(32.0f));
        if (this.u1 != z2) {
            this.u1 = z2;
            if (rf0Var != null) {
                rf0Var.setEnabled(z2);
                rf0Var.setClickable(z2);
                vu8.t(rf0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }
}
