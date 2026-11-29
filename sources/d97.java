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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d97 extends my0 {
    public boolean A1;
    public final if0 l1;
    public final boolean m1;
    public final boolean n1;
    public final qw7 o1;
    public final EditTextBoldCursor p1;
    public final wc q1;
    public final c61 r1;
    public final jo s1;
    public final ok t1;
    public final ok u1;
    public ok v1;
    public long w1;
    public int x1;
    public boolean y1;
    public final do2[] z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d97(Context context, int i, long j, e97 e97Var, zv1 zv1Var, wqb wqbVar, int i2, rfc rfcVar) {
        super(1, wqbVar, context, true);
        pk pkVar;
        long j2;
        this.w1 = -1L;
        this.z1 = new do2[1];
        this.n1 = i2;
        this.E = true;
        this.Q0 = true;
        boolean z = de2.z(i, 24, j);
        this.m1 = z;
        long f = ye7.t1(i).m4.e.f();
        pk pkVar2 = pk.a;
        this.t1 = ok.h(f, pkVar2);
        ok h = ok.h(r8.f.f(), pkVar2);
        this.u1 = h;
        if (z) {
            this.l1 = null;
        } else {
            if0 if0Var = new if0(i, wqbVar, context);
            this.l1 = if0Var;
            if0Var.setScaleX(0.6f);
            if0Var.setScaleY(0.6f);
            if0Var.setAlpha(0.0f);
            if0Var.setEnabled(false);
            if0Var.setClickable(false);
            this.c.addView(if0Var, dve.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            s1f.a(if0Var);
            if0Var.setOnClickListener(new kz(context, wqbVar, (byte) 1));
        }
        L(brb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = mk9.j(context, 0);
        linearLayout.addView(j3, dve.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = brb.G6;
        asb.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(nd6.M0(i2 == 0 ? 2131746773 : 2131746779, null));
        textView.setTypeface(hm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, dve.q(-1, -1, 1.0f, op7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = brb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView, i4, wqbVar, mode);
        s1f.a(imageView);
        imageView.setOnClickListener(new b97(this, (byte) 0));
        j3.addView(imageView, dve.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.p1 = editTextBoldCursor;
        LinearLayout j4 = mk9.j(context, 1);
        linearLayout.addView(j4, dve.l(1.0f, -1, -2));
        qw7 qw7Var = new qw7(context, null);
        this.o1 = qw7Var;
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(hm.L(42.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        asb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        qw7Var.setLeftPadding(hm.L(28.0f));
        qw7Var.e(editTextBoldCursor);
        ok okVar = e97Var.a;
        qw7Var.b(1.0f, okVar != null && !okVar.l() ? 1.0f : 0.0f, false);
        qw7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ut0(this, (byte) 14));
        qw7Var.addView(editTextBoldCursor, dve.e(-1, -2, 48));
        j4.addView(qw7Var, dve.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        qw7Var.addView(imageView2, dve.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.s1 = joVar;
        int i5 = brb.y6;
        asb.U(joVar, i5, null);
        joVar.setTextSize(hm.L(13.0f));
        joVar.setGravity(5);
        qw7Var.addView(joVar, dve.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        asb.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, dve.t(-1, -2, 55, 33, 4, 33, 0));
        wc wcVar = new wc(context, (byte) 5);
        this.q1 = wcVar;
        wcVar.setCursorSize(hm.L(20.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setTextSize(1, 17.0f);
        wcVar.setMaxLines(1);
        wcVar.setBackground(null);
        wcVar.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        asb.X(wcVar, i3, null);
        wcVar.setFocusable(false);
        wcVar.setClickable(false);
        wcVar.setEnabled(false);
        qw7 qw7Var2 = new qw7(context, null);
        qw7Var2.setText(nd6.M0(2131746771, null));
        qw7Var2.e(wcVar);
        qw7Var2.addView(wcVar, dve.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        s1f.b(qw7Var2, 0.02f, 1.2f);
        qw7Var2.setOnClickListener(new ey4(this, context, wqbVar, (byte) 9));
        j4.addView(qw7Var2, dve.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        asb.s(imageView3, i4, wqbVar, mode);
        qw7Var2.addView(imageView3, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        asb.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) hm.S2(nd6.M0(2131746789, null)));
        spannableStringBuilder.append(' ');
        ow6.s(null, null, 2131746788, new Object[]{Long.valueOf(ye7.t1(i).m4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, dve.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, dve.r(-1, -2, 80));
        c61 i6 = yqb.i(24, wqbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new fh1(this, zv1Var, i, context, wqbVar, j, rfcVar));
        if (i2 == 1) {
            i6.i(nd6.M0(2131746778, null), false, true);
        }
        linearLayout2.addView(i6, dve.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(nd6.M0(2131746775, null));
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (okVar != null) {
            pkVar = pkVar2;
            if (okVar.a == pkVar) {
                H0(ok.j(okVar.b, pkVar), !okVar.l(), true, false);
                j2 = e97Var.b;
                if (this.w1 != j2) {
                    this.w1 = j2;
                    wcVar.setText(G0(j2));
                }
                F0(false);
                this.O = linearLayout;
                editTextBoldCursor.addTextChangedListener(new ti6(this, b));
            }
        } else {
            pkVar = pkVar2;
        }
        H0(ok.j(0L, pkVar), false, true, false);
        j2 = e97Var.b;
        if (this.w1 != j2) {
        }
        F0(false);
        this.O = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ti6(this, b));
    }

    public static String G0(long j) {
        if (j <= 0) {
            return nd6.M0(2131746787, null);
        }
        String x = nd6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void E0() {
        boolean z = this.A1;
        if0 if0Var = this.l1;
        boolean z2 = z && !this.J && if0Var != null && this.b.getY() > ((float) hm.L(32.0f));
        if (this.y1 != z2) {
            this.y1 = z2;
            if (if0Var != null) {
                if0Var.setEnabled(z2);
                if0Var.setClickable(z2);
                um8.s(if0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void F0(boolean z) {
        boolean z2 = this.x1 == 0 && (this.v1.b >= 0 || this.w1 > 0);
        c61 c61Var = this.r1;
        if (c61Var.e0 != z2) {
            c61Var.setEnabled(z2);
            c61Var.setClickable(z2);
            if (z) {
                um8.s(c61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                c61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void H0(ok okVar, boolean z, boolean z2, boolean z3) {
        int i;
        ok okVar2 = this.v1;
        int i2 = this.x1;
        this.x1 = 0;
        if (okVar != null) {
            this.v1 = okVar;
            i = 0;
        } else {
            okVar = ok.j(0L, pk.a);
            this.v1 = okVar;
            i = this.x1 | 1;
            this.x1 = i;
        }
        if (this.u1.b < okVar.b) {
            this.x1 = i | 4;
        }
        if (!okVar.l() && this.t1.b > this.v1.b) {
            this.x1 |= 2;
        }
        boolean z4 = z2 || okVar2.b != this.v1.b;
        boolean z5 = z2 || i2 != this.x1;
        if (z5) {
            this.o1.a(this.x1 == 0 ? 0.0f : 1.0f);
            qw7 qw7Var = this.o1;
            int i3 = this.x1;
            if ((i3 & 4) != 0) {
                qw7Var.setText(nd6.a0(null, null, 2131744039, this.u1.g()));
            } else if ((i3 & 2) != 0) {
                qw7Var.setText(nd6.a0(null, null, 2131744038, this.t1.g()));
            } else {
                qw7Var.setText(nd6.M0(2131746772, null));
            }
        }
        if (z4 || z5) {
            c61 c61Var = this.r1;
            if (this.n1) {
                c61Var.i(nd6.M0(2131746778, null), z3, true);
            } else if (this.v1.l()) {
                c61Var.i(nd6.M0(2131746777, null), z3, true);
            } else {
                c61Var.i(h2b.Z0(false, nd6.a0(null, null, 2131746776, nd6.E(this.v1.a(), ',')), this.z1), z3, true);
            }
            F0(z3);
        }
        if (z4) {
            double d = ye7.t1(this.a).m4.A3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            dj0.h();
            sb.append(dj0.f("USD", 2, (long) (this.v1.c() * d * 100.0d), false));
            this.s1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.v1.b();
            this.p1.setText(b);
            this.p1.setSelection(b.length());
        }
    }

    @Override // my0
    public final boolean U(float f, float f2) {
        if0 if0Var;
        if (!this.y1 || (if0Var = this.l1) == null || f < if0Var.getX() || f > if0Var.getX() + if0Var.getWidth() || f2 < if0Var.getY() || f2 > if0Var.getY() + if0Var.getHeight()) {
            return super.U(f, f2);
        }
        return false;
    }

    @Override // my0
    public final void e0(float f) {
        super.e0(f);
        E0();
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        super.show();
        hm.d3(new c97(this, (byte) 0), 50L);
    }

    @Override // my0
    public final void w() {
        this.A1 = true;
        E0();
    }
}
