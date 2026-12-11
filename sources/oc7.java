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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oc7 extends vy0 {
    public final qf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final r18 k1;
    public final EditTextBoldCursor l1;
    public final gu0 m1;
    public final l61 n1;
    public final io o1;
    public final hk p1;
    public final hk q1;
    public hk r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final wo2[] v1;
    public boolean w1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oc7(Context context, int i, long j, pc7 pc7Var, hw1 hw1Var, ewb ewbVar, int i2, xkc xkcVar) {
        super(1, ewbVar, context, true);
        ik ikVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new wo2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = ve2.z(i, 24, j);
        this.i1 = z;
        long f = li7.s1(i).n4.e.f();
        ik ikVar2 = ik.a;
        this.p1 = hk.h(f, ikVar2);
        hk h = hk.h(r8.f.f(), ikVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            qf0 qf0Var = new qf0(i, ewbVar, context);
            this.h1 = qf0Var;
            qf0Var.setScaleX(0.6f);
            qf0Var.setScaleY(0.6f);
            qf0Var.setAlpha(0.0f);
            qf0Var.setEnabled(false);
            qf0Var.setClickable(false);
            this.c.addView(qf0Var, b1f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            n7f.a(qf0Var);
            qf0Var.setOnClickListener(new uz(context, ewbVar, (byte) 1));
        }
        H(jwb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = gp9.j(context, 0);
        linearLayout.addView(j3, b1f.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = jwb.G6;
        hxb.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(jh6.M0(i2 == 0 ? 2131746736 : 2131746742, null));
        textView.setTypeface(am.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, b1f.q(-1, -1, 1.0f, ru7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = jwb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView, i4, ewbVar, mode);
        n7f.a(imageView);
        imageView.setOnClickListener(new fb7(this, (byte) 2));
        j3.addView(imageView, b1f.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout j4 = gp9.j(context, 1);
        linearLayout.addView(j4, b1f.l(1.0f, -1, -2));
        r18 r18Var = new r18(context, null);
        this.k1 = r18Var;
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(am.M(42.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        hxb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        r18Var.setLeftPadding(am.M(28.0f));
        r18Var.e(editTextBoldCursor);
        hk hkVar = pc7Var.a;
        r18Var.b(1.0f, hkVar != null && !hkVar.l() ? 1.0f : 0.0f, false);
        r18Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 14));
        r18Var.addView(editTextBoldCursor, b1f.e(-1, -2, 48));
        j4.addView(r18Var, b1f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        r18Var.addView(imageView2, b1f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        io ioVar = new io(context, false, false, false);
        this.o1 = ioVar;
        int i5 = jwb.y6;
        hxb.U(ioVar, i5, null);
        ioVar.setTextSize(am.M(13.0f));
        ioVar.setGravity(5);
        r18Var.addView(ioVar, b1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        hxb.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, b1f.t(-1, -2, 55, 33, 4, 33, 0));
        gu0 gu0Var = new gu0(context, (byte) 4);
        this.m1 = gu0Var;
        gu0Var.setCursorSize(am.M(20.0f));
        gu0Var.setCursorWidth(1.5f);
        gu0Var.setTextSize(1, 17.0f);
        gu0Var.setMaxLines(1);
        gu0Var.setBackground(null);
        gu0Var.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        hxb.X(gu0Var, i3, null);
        gu0Var.setFocusable(false);
        gu0Var.setClickable(false);
        gu0Var.setEnabled(false);
        r18 r18Var2 = new r18(context, null);
        r18Var2.setText(jh6.M0(2131746734, null));
        r18Var2.e(gu0Var);
        r18Var2.addView(gu0Var, b1f.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        n7f.b(r18Var2, 0.02f, 1.2f);
        r18Var2.setOnClickListener(new n15(this, context, ewbVar, (byte) 9));
        j4.addView(r18Var2, b1f.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        hxb.s(imageView3, i4, ewbVar, mode);
        r18Var2.addView(imageView3, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        hxb.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) am.V2(jh6.M0(2131746752, null)));
        spannableStringBuilder.append(' ');
        xz6.s(null, null, 2131746751, new Object[]{Long.valueOf(li7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, b1f.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, b1f.r(-1, -2, 80));
        l61 i6 = gwb.i(24, ewbVar, context, true);
        this.n1 = i6;
        i6.setOnClickListener(new oh1(this, hw1Var, i, context, ewbVar, j, xkcVar));
        if (i2 == 1) {
            i6.i(jh6.M0(2131746741, null), false, true);
        }
        linearLayout2.addView(i6, b1f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(jh6.M0(2131746738, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (hkVar != null) {
            ikVar = ikVar2;
            if (hkVar.a == ikVar) {
                B0(hk.j(hkVar.b, ikVar), !hkVar.l(), true, false);
                j2 = pc7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    gu0Var.setText(A0(j2));
                }
                z0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new rl6(this, (byte) 3));
            }
        } else {
            ikVar = ikVar2;
        }
        B0(hk.j(0L, ikVar), false, true, false);
        j2 = pc7Var.b;
        if (this.s1 != j2) {
        }
        z0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new rl6(this, (byte) 3));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return jh6.M0(2131746750, null);
        }
        String x = jh6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(hk hkVar, boolean z, boolean z2, boolean z3) {
        int i;
        hk hkVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (hkVar != null) {
            this.r1 = hkVar;
            i = 0;
        } else {
            hkVar = hk.j(0L, ik.a);
            this.r1 = hkVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < hkVar.b) {
            this.t1 = i | 4;
        }
        if (!hkVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        boolean z4 = z2 || hkVar2.b != this.r1.b;
        boolean z5 = z2 || i2 != this.t1;
        if (z5) {
            this.k1.a(this.t1 == 0 ? 0.0f : 1.0f);
            r18 r18Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                r18Var.setText(jh6.a0(null, null, 2131743990, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                r18Var.setText(jh6.a0(null, null, 2131743989, this.p1.g()));
            } else {
                r18Var.setText(jh6.M0(2131746735, null));
            }
        }
        if (z4 || z5) {
            l61 l61Var = this.n1;
            if (this.j1) {
                l61Var.i(jh6.M0(2131746741, null), z3, true);
            } else if (this.r1.l()) {
                l61Var.i(jh6.M0(2131746740, null), z3, true);
            } else {
                l61Var.i(t7b.a1(false, jh6.a0(null, null, 2131746739, jh6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = li7.s1(this.a).n4.C3.i * 1.0E-5d;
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
        qf0 qf0Var;
        if (!this.u1 || (qf0Var = this.h1) == null || f < qf0Var.getX() || f > qf0Var.getX() + qf0Var.getWidth() || f2 < qf0Var.getY() || f2 > qf0Var.getY() + qf0Var.getHeight()) {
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
        am.g3(new qa7(this, (byte) 2), 50L);
    }

    public final void y0() {
        boolean z = this.w1;
        qf0 qf0Var = this.h1;
        boolean z2 = z && !this.I && qf0Var != null && this.b.getY() > ((float) am.M(32.0f));
        if (this.u1 != z2) {
            this.u1 = z2;
            if (qf0Var != null) {
                qf0Var.setEnabled(z2);
                qf0Var.setClickable(z2);
                zr8.s(qf0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2 = this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0);
        l61 l61Var = this.n1;
        if (l61Var.e0 != z2) {
            l61Var.setEnabled(z2);
            l61Var.setClickable(z2);
            if (z) {
                zr8.s(l61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                l61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
