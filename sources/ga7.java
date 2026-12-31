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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ga7 extends sy0 {
    public final bg0 k1;
    public final boolean l1;
    public final boolean m1;
    public final m08 n1;
    public final EditTextBoldCursor o1;
    public final yc p1;
    public final k61 q1;
    public final xo r1;
    public final wk s1;
    public final wk t1;
    public wk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final fn2[] y1;
    public boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ga7(Context context, int i, long j, ha7 ha7Var, wu1 wu1Var, wue wueVar, int i2, yjf yjfVar) {
        super(1, wueVar, context, true);
        xk xkVar;
        long j2;
        this.v1 = -1L;
        this.y1 = new fn2[1];
        this.m1 = i2;
        this.y = true;
        this.R0 = true;
        boolean z = gd2.z(i, 24, j);
        this.l1 = z;
        long f = gg7.w1(i).r4.e.f();
        xk xkVar2 = xk.a;
        this.s1 = wk.h(f, xkVar2);
        wk h = wk.h(r8.f.f(), xkVar2);
        this.t1 = h;
        if (z) {
            this.k1 = null;
        } else {
            bg0 bg0Var = new bg0(i, wueVar, context);
            this.k1 = bg0Var;
            bg0Var.setScaleX(0.6f);
            bg0Var.setScaleY(0.6f);
            bg0Var.setAlpha(0.0f);
            bg0Var.setEnabled(false);
            bg0Var.setClickable(false);
            this.c.addView(bg0Var, g2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            u8i.a(bg0Var);
            bg0Var.setOnClickListener(new g00(context, wueVar, (byte) 1));
        }
        F(ave.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = dd8.j(context, 0);
        linearLayout.addView(j3, g2i.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = ave.A6;
        bwe.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(rf6.M0(i2 == 0 ? 2131746609 : 2131746615, null));
        textView.setTypeface(pm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, g2i.q(-1, -1, 1.0f, ws7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = ave.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i4, wueVar, mode);
        u8i.a(imageView);
        imageView.setOnClickListener(new ln6(this, (byte) 5));
        j3.addView(imageView, g2i.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.o1 = editTextBoldCursor;
        LinearLayout j4 = dd8.j(context, 1);
        linearLayout.addView(j4, g2i.l(1.0f, -1, -2));
        m08 m08Var = new m08(context, null);
        this.n1 = m08Var;
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pm.M(42.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        bwe.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        m08Var.setLeftPadding(pm.M(28.0f));
        m08Var.e(editTextBoldCursor);
        wk wkVar = ha7Var.a;
        m08Var.b(1.0f, wkVar != null && !wkVar.l() ? 1.0f : 0.0f, false);
        m08Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new au0(this, (byte) 14));
        m08Var.addView(editTextBoldCursor, g2i.e(-1, -2, 48));
        j4.addView(m08Var, g2i.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        m08Var.addView(imageView2, g2i.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        xo xoVar = new xo(context, false, false, false);
        this.r1 = xoVar;
        int i5 = ave.s6;
        bwe.U(xoVar, i5, null);
        xoVar.setTextSize(pm.M(13.0f));
        xoVar.setGravity(5);
        m08Var.addView(xoVar, g2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        bwe.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, g2i.t(-1, -2, 55, 33, 4, 33, 0));
        yc ycVar = new yc(context, (byte) 5);
        this.p1 = ycVar;
        ycVar.setCursorSize(pm.M(20.0f));
        ycVar.setCursorWidth(1.5f);
        ycVar.setTextSize(1, 17.0f);
        ycVar.setMaxLines(1);
        ycVar.setBackground(null);
        ycVar.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        bwe.X(ycVar, i3, null);
        ycVar.setFocusable(false);
        ycVar.setClickable(false);
        ycVar.setEnabled(false);
        m08 m08Var2 = new m08(context, null);
        m08Var2.setText(rf6.M0(2131746607, null));
        m08Var2.e(ycVar);
        m08Var2.addView(ycVar, g2i.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        u8i.b(m08Var2, 0.02f, 1.2f);
        m08Var2.setOnClickListener(new v05(this, context, wueVar, (byte) 9));
        j4.addView(m08Var2, g2i.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        bwe.s(imageView3, i4, wueVar, mode);
        m08Var2.addView(imageView3, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        bwe.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131746625, null)));
        spannableStringBuilder.append(' ');
        zo6.v(null, null, 2131746624, new Object[]{Long.valueOf(gg7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, g2i.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, g2i.r(-1, -2, 80));
        k61 i6 = loa.i(24, wueVar, context, true);
        this.q1 = i6;
        i6.setOnClickListener(new wg1(this, wu1Var, i, context, wueVar, j, yjfVar));
        if (i2 == 1) {
            i6.i(rf6.M0(2131746614, null), false, true);
        }
        linearLayout2.addView(i6, g2i.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(rf6.M0(2131746611, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (wkVar != null) {
            xkVar = xkVar2;
            if (wkVar.a == xkVar) {
                B0(wk.j(wkVar.b, xkVar), !wkVar.l(), true, false);
                j2 = ha7Var.b;
                if (this.v1 != j2) {
                    this.v1 = j2;
                    ycVar.setText(A0(j2));
                }
                z0(false);
                this.Q = linearLayout;
                editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 12));
            }
        } else {
            xkVar = xkVar2;
        }
        B0(wk.j(0L, xkVar), false, true, false);
        j2 = ha7Var.b;
        if (this.v1 != j2) {
        }
        z0(false);
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 12));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return rf6.M0(2131746623, null);
        }
        String x = rf6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(wk wkVar, boolean z, boolean z2, boolean z3) {
        int i;
        wk wkVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (wkVar != null) {
            this.u1 = wkVar;
            i = 0;
        } else {
            wkVar = wk.j(0L, xk.a);
            this.u1 = wkVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < wkVar.b) {
            this.w1 = i | 4;
        }
        if (!wkVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        boolean z4 = z2 || wkVar2.b != this.u1.b;
        boolean z5 = z2 || i2 != this.w1;
        if (z5) {
            this.n1.a(this.w1 == 0 ? 0.0f : 1.0f);
            m08 m08Var = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                m08Var.setText(rf6.a0(null, null, 2131743831, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                m08Var.setText(rf6.a0(null, null, 2131743830, this.s1.g()));
            } else {
                m08Var.setText(rf6.M0(2131746608, null));
            }
        }
        if (z4 || z5) {
            k61 k61Var = this.q1;
            if (this.m1) {
                k61Var.i(rf6.M0(2131746614, null), z3, true);
            } else if (this.u1.l()) {
                k61Var.i(rf6.M0(2131746613, null), z3, true);
            } else {
                k61Var.i(n2b.h1(false, rf6.a0(null, null, 2131746612, rf6.E(this.u1.a(), ',')), this.y1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = gg7.w1(this.a).r4.K3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            wj0.h();
            sb.append(wj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override // sy0
    public final boolean P(float f, float f2) {
        bg0 bg0Var;
        if (!this.x1 || (bg0Var = this.k1) == null || f < bg0Var.getX() || f > bg0Var.getX() + bg0Var.getWidth() || f2 < bg0Var.getY() || f2 > bg0Var.getY() + bg0Var.getHeight()) {
            return super.P(f, f2);
        }
        return false;
    }

    @Override // sy0
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override // sy0
    public final void i0() {
        this.z1 = true;
        y0();
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new pt6(this, (byte) 10), 50L);
    }

    public final void y0() {
        boolean z = this.z1;
        bg0 bg0Var = this.k1;
        boolean z2 = z && !this.L && bg0Var != null && this.b.getY() > ((float) pm.M(32.0f));
        if (this.x1 != z2) {
            this.x1 = z2;
            if (bg0Var != null) {
                bg0Var.setEnabled(z2);
                bg0Var.setClickable(z2);
                qp8.t(bg0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2 = this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0);
        k61 k61Var = this.q1;
        if (k61Var.h0 != z2) {
            k61Var.setEnabled(z2);
            k61Var.setClickable(z2);
            if (z) {
                qp8.t(k61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                k61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
