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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tk7 extends i01 {
    public final dh0 k1;
    public final boolean l1;
    public final boolean m1;
    public final ab8 n1;
    public final EditTextBoldCursor o1;
    public final ad p1;
    public final f81 q1;
    public final kp r1;
    public final jl s1;
    public final jl t1;
    public jl u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final pr2[] y1;
    public boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tk7(Context context, int i, long j, uk7 uk7Var, yx1 yx1Var, h8c h8cVar, int i2, kyc kycVar) {
        super(1, h8cVar, context, true);
        kl klVar;
        long j2;
        this.v1 = -1L;
        this.y1 = new pr2[1];
        this.m1 = i2;
        this.y = true;
        this.R0 = true;
        boolean z = hh2.z(i, 24, j);
        this.l1 = z;
        long f = pq7.v1(i).r4.e.f();
        kl klVar2 = kl.a;
        this.s1 = jl.h(f, klVar2);
        jl h = jl.h(r8.f.f(), klVar2);
        this.t1 = h;
        if (z) {
            this.k1 = null;
        } else {
            dh0 dh0Var = new dh0(i, h8cVar, context);
            this.k1 = dh0Var;
            dh0Var.setScaleX(0.6f);
            dh0Var.setScaleY(0.6f);
            dh0Var.setAlpha(0.0f);
            dh0Var.setEnabled(false);
            dh0Var.setClickable(false);
            this.c.addView(dh0Var, mgf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            anf.a(dh0Var);
            dh0Var.setOnClickListener(new b10(context, h8cVar, (byte) 1));
        }
        H(l8c.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = dg9.j(context, 0);
        linearLayout.addView(j3, mgf.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = l8c.A6;
        n9c.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(xo6.M0(i2 == 0 ? 2131746639 : 2131746645, null));
        textView.setTypeface(cn.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, mgf.q(-1, -1, 1.0f, j38.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = l8c.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i4, h8cVar, mode);
        anf.a(imageView);
        imageView.setOnClickListener(new jx6(this, (byte) 4));
        j3.addView(imageView, mgf.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.o1 = editTextBoldCursor;
        LinearLayout j4 = dg9.j(context, 1);
        linearLayout.addView(j4, mgf.l(1.0f, -1, -2));
        ab8 ab8Var = new ab8(context, null);
        this.n1 = ab8Var;
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(cn.M(42.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        n9c.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        ab8Var.setLeftPadding(cn.M(28.0f));
        ab8Var.e(editTextBoldCursor);
        jl jlVar = uk7Var.a;
        ab8Var.b(1.0f, jlVar != null && !jlVar.l() ? 1.0f : 0.0f, false);
        ab8Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new qv0(this, (byte) 14));
        ab8Var.addView(editTextBoldCursor, mgf.e(-1, -2, 48));
        j4.addView(ab8Var, mgf.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        ab8Var.addView(imageView2, mgf.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        kp kpVar = new kp(context, false, false, false);
        this.r1 = kpVar;
        int i5 = l8c.s6;
        n9c.U(kpVar, i5, null);
        kpVar.setTextSize(cn.M(13.0f));
        kpVar.setGravity(5);
        ab8Var.addView(kpVar, mgf.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        n9c.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, mgf.t(-1, -2, 55, 33, 4, 33, 0));
        ad adVar = new ad(context, (byte) 5);
        this.p1 = adVar;
        adVar.setCursorSize(cn.M(20.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setTextSize(1, 17.0f);
        adVar.setMaxLines(1);
        adVar.setBackground(null);
        adVar.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        n9c.X(adVar, i3, null);
        adVar.setFocusable(false);
        adVar.setClickable(false);
        adVar.setEnabled(false);
        ab8 ab8Var2 = new ab8(context, null);
        ab8Var2.setText(xo6.M0(2131746637, null));
        ab8Var2.e(adVar);
        ab8Var2.addView(adVar, mgf.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        anf.b(ab8Var2, 0.02f, 1.2f);
        ab8Var2.setOnClickListener(new r75(this, context, h8cVar, (byte) 9));
        j4.addView(ab8Var2, mgf.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        n9c.s(imageView3, i4, h8cVar, mode);
        ab8Var2.addView(imageView3, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        n9c.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131746655, null)));
        spannableStringBuilder.append(' ');
        yz6.t(null, null, 2131746654, new Object[]{Long.valueOf(pq7.v1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, mgf.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, mgf.r(-1, -2, 80));
        f81 g = xyb.g(24, h8cVar, context, true);
        this.q1 = g;
        g.setOnClickListener(new jj1(this, yx1Var, i, context, h8cVar, j, kycVar));
        if (i2 == 1) {
            g.i(xo6.M0(2131746644, null), false, true);
        }
        linearLayout2.addView(g, mgf.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(xo6.M0(2131746641, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (jlVar != null) {
            klVar = klVar2;
            if (jlVar.a == klVar) {
                C0(jl.j(jlVar.b, klVar), !jlVar.l(), true, false);
                j2 = uk7Var.b;
                if (this.v1 != j2) {
                    this.v1 = j2;
                    adVar.setText(B0(j2));
                }
                A0(false);
                this.Q = linearLayout;
                editTextBoldCursor.addTextChangedListener(new os6(this, (byte) 4));
            }
        } else {
            klVar = klVar2;
        }
        C0(jl.j(0L, klVar), false, true, false);
        j2 = uk7Var.b;
        if (this.v1 != j2) {
        }
        A0(false);
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new os6(this, (byte) 4));
    }

    public static String B0(long j) {
        if (j <= 0) {
            return xo6.M0(2131746653, null);
        }
        String x = xo6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void A0(boolean z) {
        boolean z2 = this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0);
        f81 f81Var = this.q1;
        if (f81Var.h0 != z2) {
            f81Var.setEnabled(z2);
            f81Var.setClickable(z2);
            if (z) {
                j19.t(f81Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                f81Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void C0(jl jlVar, boolean z, boolean z2, boolean z3) {
        int i;
        jl jlVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (jlVar != null) {
            this.u1 = jlVar;
            i = 0;
        } else {
            jlVar = jl.j(0L, kl.a);
            this.u1 = jlVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < jlVar.b) {
            this.w1 = i | 4;
        }
        if (!jlVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        boolean z4 = z2 || jlVar2.b != this.u1.b;
        boolean z5 = z2 || i2 != this.w1;
        if (z5) {
            this.n1.a(this.w1 == 0 ? 0.0f : 1.0f);
            ab8 ab8Var = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                ab8Var.setText(xo6.a0(null, null, 2131743864, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                ab8Var.setText(xo6.a0(null, null, 2131743863, this.s1.g()));
            } else {
                ab8Var.setText(xo6.M0(2131746638, null));
            }
        }
        if (z4 || z5) {
            f81 f81Var = this.q1;
            if (this.m1) {
                f81Var.i(xo6.M0(2131746644, null), z3, true);
            } else if (this.u1.l()) {
                f81Var.i(xo6.M0(2131746643, null), z3, true);
            } else {
                f81Var.i(djb.h1(false, xo6.a0(null, null, 2131746642, xo6.E(this.u1.a(), ',')), this.y1), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            double d = pq7.v1(this.a).r4.H3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            yk0.h();
            sb.append(yk0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override // i01
    public final boolean Q(float f, float f2) {
        dh0 dh0Var;
        if (!this.x1 || (dh0Var = this.k1) == null || f < dh0Var.getX() || f > dh0Var.getX() + dh0Var.getWidth() || f2 < dh0Var.getY() || f2 > dh0Var.getY() + dh0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // i01
    public final void a0(float f) {
        super.a0(f);
        z0();
    }

    @Override // i01
    public final void i0() {
        this.z1 = true;
        z0();
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        cn.h3(new j57(this, (byte) 9), 50L);
    }

    public final void z0() {
        boolean z = this.z1;
        dh0 dh0Var = this.k1;
        boolean z2 = z && !this.L && dh0Var != null && this.b.getY() > ((float) cn.M(32.0f));
        if (this.x1 != z2) {
            this.x1 = z2;
            if (dh0Var != null) {
                dh0Var.setEnabled(z2);
                dh0Var.setClickable(z2);
                j19.t(dh0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }
}
