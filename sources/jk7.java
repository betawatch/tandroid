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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jk7 extends d01 {
    public final ah0 k1;
    public final boolean l1;
    public final boolean m1;
    public final wa8 n1;
    public final EditTextBoldCursor o1;
    public final ad p1;
    public final z71 q1;
    public final ip r1;
    public final hl s1;
    public final hl t1;
    public hl u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final hr2[] y1;
    public boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jk7(Context context, int i, long j, kk7 kk7Var, rx1 rx1Var, krd krdVar, int i2, qhe qheVar) {
        super(1, krdVar, context, true);
        il ilVar;
        long j2;
        this.v1 = -1L;
        this.y1 = new hr2[1];
        this.m1 = i2;
        this.y = true;
        this.R0 = true;
        boolean z = yg2.z(i, 24, j);
        this.l1 = z;
        long f = kq7.w1(i).r4.e.f();
        il ilVar2 = il.a;
        this.s1 = hl.h(f, ilVar2);
        hl h = hl.h(r8.f.f(), ilVar2);
        this.t1 = h;
        if (z) {
            this.k1 = null;
        } else {
            ah0 ah0Var = new ah0(i, krdVar, context);
            this.k1 = ah0Var;
            ah0Var.setScaleX(0.6f);
            ah0Var.setScaleY(0.6f);
            ah0Var.setAlpha(0.0f);
            ah0Var.setEnabled(false);
            ah0Var.setClickable(false);
            this.c.addView(ah0Var, tzg.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            m6h.a(ah0Var);
            ah0Var.setOnClickListener(new z00(context, krdVar, (byte) 1));
        }
        G(ord.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = de9.j(context, 0);
        linearLayout.addView(j3, tzg.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = ord.A6;
        qsd.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(qo6.M0(i2 == 0 ? 2131746642 : 2131746648, null));
        textView.setTypeface(an.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, tzg.q(-1, -1, 1.0f, e38.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = ord.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i4, krdVar, mode);
        m6h.a(imageView);
        imageView.setOnClickListener(new pw6(this, (byte) 5));
        j3.addView(imageView, tzg.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.o1 = editTextBoldCursor;
        LinearLayout j4 = de9.j(context, 1);
        linearLayout.addView(j4, tzg.l(1.0f, -1, -2));
        wa8 wa8Var = new wa8(context, null);
        this.n1 = wa8Var;
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(an.M(42.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        qsd.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        wa8Var.setLeftPadding(an.M(28.0f));
        wa8Var.e(editTextBoldCursor);
        hl hlVar = kk7Var.a;
        wa8Var.b(1.0f, hlVar != null && !hlVar.l() ? 1.0f : 0.0f, false);
        wa8Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, (byte) 14));
        wa8Var.addView(editTextBoldCursor, tzg.e(-1, -2, 48));
        j4.addView(wa8Var, tzg.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        wa8Var.addView(imageView2, tzg.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.r1 = ipVar;
        int i5 = ord.s6;
        qsd.U(ipVar, i5, null);
        ipVar.setTextSize(an.M(13.0f));
        ipVar.setGravity(5);
        wa8Var.addView(ipVar, tzg.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        qsd.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, tzg.t(-1, -2, 55, 33, 4, 33, 0));
        ad adVar = new ad(context, (byte) 5);
        this.p1 = adVar;
        adVar.setCursorSize(an.M(20.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setTextSize(1, 17.0f);
        adVar.setMaxLines(1);
        adVar.setBackground(null);
        adVar.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        qsd.X(adVar, i3, null);
        adVar.setFocusable(false);
        adVar.setClickable(false);
        adVar.setEnabled(false);
        wa8 wa8Var2 = new wa8(context, null);
        wa8Var2.setText(qo6.M0(2131746640, null));
        wa8Var2.e(adVar);
        wa8Var2.addView(adVar, tzg.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        m6h.b(wa8Var2, 0.02f, 1.2f);
        wa8Var2.setOnClickListener(new l75(this, context, krdVar, (byte) 9));
        j4.addView(wa8Var2, tzg.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        qsd.s(imageView3, i4, krdVar, mode);
        wa8Var2.addView(imageView3, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        qsd.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131746658, null)));
        spannableStringBuilder.append(' ');
        qz6.u(null, null, 2131746657, new Object[]{Long.valueOf(kq7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, tzg.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, tzg.r(-1, -2, 80));
        z71 g = ayb.g(24, krdVar, context, true);
        this.q1 = g;
        g.setOnClickListener(new wi1(this, rx1Var, i, context, krdVar, j, qheVar));
        if (i2 == 1) {
            g.i(qo6.M0(2131746647, null), false, true);
        }
        linearLayout2.addView(g, tzg.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(qo6.M0(2131746644, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (hlVar != null) {
            ilVar = ilVar2;
            if (hlVar.a == ilVar) {
                C0(hl.j(hlVar.b, ilVar), !hlVar.l(), true, false);
                j2 = kk7Var.b;
                if (this.v1 != j2) {
                    this.v1 = j2;
                    adVar.setText(B0(j2));
                }
                A0(false);
                this.Q = linearLayout;
                editTextBoldCursor.addTextChangedListener(new is6(this, (byte) 4));
            }
        } else {
            ilVar = ilVar2;
        }
        C0(hl.j(0L, ilVar), false, true, false);
        j2 = kk7Var.b;
        if (this.v1 != j2) {
        }
        A0(false);
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new is6(this, (byte) 4));
    }

    public static String B0(long j) {
        if (j <= 0) {
            return qo6.M0(2131746656, null);
        }
        String x = qo6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void A0(boolean z) {
        boolean z2 = this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0);
        z71 z71Var = this.q1;
        if (z71Var.h0 != z2) {
            z71Var.setEnabled(z2);
            z71Var.setClickable(z2);
            if (z) {
                g19.t(z71Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                z71Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void C0(hl hlVar, boolean z, boolean z2, boolean z3) {
        int i;
        hl hlVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (hlVar != null) {
            this.u1 = hlVar;
            i = 0;
        } else {
            hlVar = hl.j(0L, il.a);
            this.u1 = hlVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < hlVar.b) {
            this.w1 = i | 4;
        }
        if (!hlVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        boolean z4 = z2 || hlVar2.b != this.u1.b;
        boolean z5 = z2 || i2 != this.w1;
        if (z5) {
            this.n1.a(this.w1 == 0 ? 0.0f : 1.0f);
            wa8 wa8Var = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                wa8Var.setText(qo6.a0(null, null, 2131743867, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                wa8Var.setText(qo6.a0(null, null, 2131743866, this.s1.g()));
            } else {
                wa8Var.setText(qo6.M0(2131746641, null));
            }
        }
        if (z4 || z5) {
            z71 z71Var = this.q1;
            if (this.m1) {
                z71Var.i(qo6.M0(2131746647, null), z3, true);
            } else if (this.u1.l()) {
                z71Var.i(qo6.M0(2131746646, null), z3, true);
            } else {
                z71Var.i(wib.h1(false, qo6.a0(null, null, 2131746645, qo6.E(this.u1.a(), ',')), this.y1), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            double d = kq7.w1(this.a).r4.J3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override // d01
    public final boolean Q(float f, float f2) {
        ah0 ah0Var;
        if (!this.x1 || (ah0Var = this.k1) == null || f < ah0Var.getX() || f > ah0Var.getX() + ah0Var.getWidth() || f2 < ah0Var.getY() || f2 > ah0Var.getY() + ah0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // d01
    public final void a0(float f) {
        super.a0(f);
        z0();
    }

    @Override // d01
    public final void j0() {
        this.z1 = true;
        z0();
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        an.i3(new c57(this, (byte) 9), 50L);
    }

    public final void z0() {
        boolean z = this.z1;
        ah0 ah0Var = this.k1;
        boolean z2 = z && !this.L && ah0Var != null && this.b.getY() > ((float) an.M(32.0f));
        if (this.x1 != z2) {
            this.x1 = z2;
            if (ah0Var != null) {
                ah0Var.setEnabled(z2);
                ah0Var.setClickable(z2);
                g19.t(ah0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }
}
