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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ka7 extends yx0 {
    public final se0 h1;
    public final boolean i1;
    public final boolean j1;
    public final sy7 k1;
    public final EditTextBoldCursor l1;
    public final jt0 m1;
    public final o51 n1;
    public final hn o1;
    public final nj p1;
    public final nj q1;
    public nj r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final zn2[] v1;
    public boolean w1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ka7(Context context, int i, long j, la7 la7Var, ov1 ov1Var, atb atbVar, int i2, vhc vhcVar) {
        super(1, atbVar, context, true);
        oj ojVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new zn2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = ae2.z(i, 24, j);
        this.i1 = z;
        long f = fg7.s1(i).l4.e.f();
        oj ojVar2 = oj.a;
        this.p1 = nj.h(f, ojVar2);
        nj h = nj.h(r8.f.f(), ojVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            se0 se0Var = new se0(i, atbVar, context);
            this.h1 = se0Var;
            se0Var.setScaleX(0.6f);
            se0Var.setScaleY(0.6f);
            se0Var.setAlpha(0.0f);
            se0Var.setEnabled(false);
            se0Var.setClickable(false);
            this.c.addView(se0Var, vxe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            g4f.a(se0Var);
            se0Var.setOnClickListener(new wy(context, atbVar, (byte) 1));
        }
        I(etb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i3 = nm9.i(context, 0);
        linearLayout.addView(i3, vxe.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i4 = etb.G6;
        cub.X(textView, i4, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(ue6.M0(i2 == 0 ? 2131746792 : 2131746798, null));
        textView.setTypeface(gl.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        i3.addView(textView, vxe.q(-1, -1, 1.0f, or7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i5 = etb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.s(imageView, i5, atbVar, mode);
        g4f.a(imageView);
        imageView.setOnClickListener(new sd5(this, (byte) 29));
        i3.addView(imageView, vxe.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout i6 = nm9.i(context, 1);
        linearLayout.addView(i6, vxe.l(1.0f, -1, -2));
        sy7 sy7Var = new sy7(context, null);
        this.k1 = sy7Var;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(42.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        cub.X(editTextBoldCursor, i4, null);
        editTextBoldCursor.requestFocus();
        sy7Var.setLeftPadding(gl.M(28.0f));
        sy7Var.e(editTextBoldCursor);
        nj njVar = la7Var.a;
        sy7Var.b(1.0f, njVar != null && !njVar.l() ? 1.0f : 0.0f, false);
        sy7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ft0(this, (byte) 14));
        sy7Var.addView(editTextBoldCursor, vxe.e(-1, -2, 48));
        i6.addView(sy7Var, vxe.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        sy7Var.addView(imageView2, vxe.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.o1 = hnVar;
        int i7 = etb.y6;
        cub.U(hnVar, i7, null);
        hnVar.setTextSize(gl.M(13.0f));
        hnVar.setGravity(5);
        sy7Var.addView(hnVar, vxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        cub.X(textView2, i7, null);
        textView2.setTextSize(1, 13.0f);
        i6.addView(textView2, vxe.t(-1, -2, 55, 33, 4, 33, 0));
        jt0 jt0Var = new jt0(context, (byte) 4);
        this.m1 = jt0Var;
        jt0Var.setCursorSize(gl.M(20.0f));
        jt0Var.setCursorWidth(1.5f);
        jt0Var.setTextSize(1, 17.0f);
        jt0Var.setMaxLines(1);
        jt0Var.setBackground(null);
        jt0Var.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        cub.X(jt0Var, i4, null);
        jt0Var.setFocusable(false);
        jt0Var.setClickable(false);
        jt0Var.setEnabled(false);
        sy7 sy7Var2 = new sy7(context, null);
        sy7Var2.setText(ue6.M0(2131746790, null));
        sy7Var2.e(jt0Var);
        sy7Var2.addView(jt0Var, vxe.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        g4f.b(sy7Var2, 0.02f, 1.2f);
        sy7Var2.setOnClickListener(new zy4(this, context, atbVar, (byte) 9));
        i6.addView(sy7Var2, vxe.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        cub.s(imageView3, i5, atbVar, mode);
        sy7Var2.addView(imageView3, vxe.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        cub.X(textView3, i7, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) gl.T2(ue6.M0(2131746808, null)));
        spannableStringBuilder.append(' ');
        rw6.t(null, null, 2131746807, new Object[]{Long.valueOf(fg7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        i6.addView(textView3, vxe.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, vxe.r(-1, -2, 80));
        o51 i8 = psb.i(24, atbVar, context, true);
        this.n1 = i8;
        i8.setOnClickListener(new tg1(this, ov1Var, i, context, atbVar, j, vhcVar));
        if (i2 == 1) {
            i8.i(ue6.M0(2131746797, null), false, true);
        }
        linearLayout2.addView(i8, vxe.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(ue6.M0(2131746794, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (njVar != null) {
            ojVar = ojVar2;
            if (njVar.a == ojVar) {
                B0(nj.j(njVar.b, ojVar), !njVar.l(), true, false);
                j2 = la7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    jt0Var.setText(A0(j2));
                }
                z0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new uk6(this, (byte) 1));
            }
        } else {
            ojVar = ojVar2;
        }
        B0(nj.j(0L, ojVar), false, true, false);
        j2 = la7Var.b;
        if (this.s1 != j2) {
        }
        z0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new uk6(this, (byte) 1));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return ue6.M0(2131746806, null);
        }
        String x = ue6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(nj njVar, boolean z, boolean z2, boolean z3) {
        int i;
        nj njVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (njVar != null) {
            this.r1 = njVar;
            i = 0;
        } else {
            njVar = nj.j(0L, oj.a);
            this.r1 = njVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < njVar.b) {
            this.t1 = i | 4;
        }
        if (!njVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        boolean z4 = z2 || njVar2.b != this.r1.b;
        boolean z5 = z2 || i2 != this.t1;
        if (z5) {
            this.k1.a(this.t1 == 0 ? 0.0f : 1.0f);
            sy7 sy7Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                sy7Var.setText(ue6.a0(null, null, 2131744058, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                sy7Var.setText(ue6.a0(null, null, 2131744057, this.p1.g()));
            } else {
                sy7Var.setText(ue6.M0(2131746791, null));
            }
        }
        if (z4 || z5) {
            o51 o51Var = this.n1;
            if (this.j1) {
                o51Var.i(ue6.M0(2131746797, null), z3, true);
            } else if (this.r1.l()) {
                o51Var.i(ue6.M0(2131746796, null), z3, true);
            } else {
                o51Var.i(m4b.Z0(false, ue6.a0(null, null, 2131746795, ue6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = fg7.s1(this.a).l4.B3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (this.r1.c() * d * 100.0d), false));
            this.o1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.r1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // yx0
    public final boolean R(float f, float f2) {
        se0 se0Var;
        if (!this.u1 || (se0Var = this.h1) == null || f < se0Var.getX() || f > se0Var.getX() + se0Var.getWidth() || f2 < se0Var.getY() || f2 > se0Var.getY() + se0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // yx0
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override // yx0
    public final void i0() {
        this.w1 = true;
        y0();
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        gl.e3(new ja7(this, (byte) 0), 50L);
    }

    public final void y0() {
        boolean z = this.w1;
        se0 se0Var = this.h1;
        boolean z2 = z && !this.I && se0Var != null && this.b.getY() > ((float) gl.M(32.0f));
        if (this.u1 != z2) {
            this.u1 = z2;
            if (se0Var != null) {
                se0Var.setEnabled(z2);
                se0Var.setClickable(z2);
                zo8.s(se0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2 = this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0);
        o51 o51Var = this.n1;
        if (o51Var.e0 != z2) {
            o51Var.setEnabled(z2);
            o51Var.setClickable(z2);
            if (z) {
                zo8.s(o51Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                o51Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
