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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r77 extends ny0 {
    public final ag0 k1;
    public final boolean l1;
    public final boolean m1;
    public final wx7 n1;
    public final EditTextBoldCursor o1;
    public final yc p1;
    public final e61 q1;
    public final xo r1;
    public final wk s1;
    public final wk t1;
    public wk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final jm2[] y1;
    public boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r77(Context context, int i, long j, s77 s77Var, ku1 ku1Var, ave aveVar, int i2, xjf xjfVar) {
        super(1, aveVar, context, true);
        xk xkVar;
        long j2;
        this.v1 = -1L;
        this.y1 = new jm2[1];
        this.m1 = i2;
        this.y = true;
        this.R0 = true;
        boolean z = lc2.z(i, 24, j);
        this.l1 = z;
        long f = rd7.w1(i).r4.e.f();
        xk xkVar2 = xk.a;
        this.s1 = wk.h(f, xkVar2);
        wk h = wk.h(r8.f.f(), xkVar2);
        this.t1 = h;
        if (z) {
            this.k1 = null;
        } else {
            ag0 ag0Var = new ag0(i, aveVar, context);
            this.k1 = ag0Var;
            ag0Var.setScaleX(0.6f);
            ag0Var.setScaleY(0.6f);
            ag0Var.setAlpha(0.0f);
            ag0Var.setEnabled(false);
            ag0Var.setClickable(false);
            this.c.addView(ag0Var, f2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            bai.a(ag0Var);
            ag0Var.setOnClickListener(new f00(context, aveVar, (byte) 1));
        }
        G(eve.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = s98.j(context, 0);
        linearLayout.addView(j3, f2i.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = eve.A6;
        fwe.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(md6.M0(i2 == 0 ? 2131746609 : 2131746615, null));
        textView.setTypeface(pm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, f2i.q(-1, -1, 1.0f, jq7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = eve.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView, i4, aveVar, mode);
        bai.a(imageView);
        imageView.setOnClickListener(new gl6(this, (byte) 5));
        j3.addView(imageView, f2i.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.o1 = editTextBoldCursor;
        LinearLayout j4 = s98.j(context, 1);
        linearLayout.addView(j4, f2i.l(1.0f, -1, -2));
        wx7 wx7Var = new wx7(context, null);
        this.n1 = wx7Var;
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pm.M(42.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        fwe.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        wx7Var.setLeftPadding(pm.M(28.0f));
        wx7Var.e(editTextBoldCursor);
        wk wkVar = s77Var.a;
        wx7Var.b(1.0f, wkVar != null && !wkVar.l() ? 1.0f : 0.0f, false);
        wx7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 14));
        wx7Var.addView(editTextBoldCursor, f2i.e(-1, -2, 48));
        j4.addView(wx7Var, f2i.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        wx7Var.addView(imageView2, f2i.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        xo xoVar = new xo(context, false, false, false);
        this.r1 = xoVar;
        int i5 = eve.s6;
        fwe.U(xoVar, i5, null);
        xoVar.setTextSize(pm.M(13.0f));
        xoVar.setGravity(5);
        wx7Var.addView(xoVar, f2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        fwe.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, f2i.t(-1, -2, 55, 33, 4, 33, 0));
        yc ycVar = new yc(context, (byte) 5);
        this.p1 = ycVar;
        ycVar.setCursorSize(pm.M(20.0f));
        ycVar.setCursorWidth(1.5f);
        ycVar.setTextSize(1, 17.0f);
        ycVar.setMaxLines(1);
        ycVar.setBackground(null);
        ycVar.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        fwe.X(ycVar, i3, null);
        ycVar.setFocusable(false);
        ycVar.setClickable(false);
        ycVar.setEnabled(false);
        wx7 wx7Var2 = new wx7(context, null);
        wx7Var2.setText(md6.M0(2131746607, null));
        wx7Var2.e(ycVar);
        wx7Var2.addView(ycVar, f2i.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        bai.b(wx7Var2, 0.02f, 1.2f);
        wx7Var2.setOnClickListener(new zy4(this, context, aveVar, (byte) 9));
        j4.addView(wx7Var2, f2i.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        fwe.s(imageView3, i4, aveVar, mode);
        wx7Var2.addView(imageView3, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        fwe.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) pm.X2(md6.M0(2131746625, null)));
        spannableStringBuilder.append(' ');
        tm6.w(null, null, 2131746624, new Object[]{Long.valueOf(rd7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, f2i.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, f2i.r(-1, -2, 80));
        e61 g = dja.g(24, aveVar, context, true);
        this.q1 = g;
        g.setOnClickListener(new qg1(this, ku1Var, i, context, aveVar, j, xjfVar));
        if (i2 == 1) {
            g.i(md6.M0(2131746614, null), false, true);
        }
        linearLayout2.addView(g, f2i.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(md6.M0(2131746611, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (wkVar != null) {
            xkVar = xkVar2;
            if (wkVar.a == xkVar) {
                C0(wk.j(wkVar.b, xkVar), !wkVar.l(), true, false);
                j2 = s77Var.b;
                if (this.v1 != j2) {
                    this.v1 = j2;
                    ycVar.setText(B0(j2));
                }
                A0(false);
                this.Q = linearLayout;
                editTextBoldCursor.addTextChangedListener(new jx4(this, (byte) 12));
            }
        } else {
            xkVar = xkVar2;
        }
        C0(wk.j(0L, xkVar), false, true, false);
        j2 = s77Var.b;
        if (this.v1 != j2) {
        }
        A0(false);
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new jx4(this, (byte) 12));
    }

    public static String B0(long j) {
        if (j <= 0) {
            return md6.M0(2131746623, null);
        }
        String x = md6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void A0(boolean z) {
        boolean z2 = this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0);
        e61 e61Var = this.q1;
        if (e61Var.h0 != z2) {
            e61Var.setEnabled(z2);
            e61Var.setClickable(z2);
            if (z) {
                qm8.t(e61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                e61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void C0(wk wkVar, boolean z, boolean z2, boolean z3) {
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
            wx7 wx7Var = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                wx7Var.setText(md6.a0(null, null, 2131743769, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                wx7Var.setText(md6.a0(null, null, 2131743768, this.s1.g()));
            } else {
                wx7Var.setText(md6.M0(2131746608, null));
            }
        }
        if (z4 || z5) {
            e61 e61Var = this.q1;
            if (this.m1) {
                e61Var.i(md6.M0(2131746614, null), z3, true);
            } else if (this.u1.l()) {
                e61Var.i(md6.M0(2131746613, null), z3, true);
            } else {
                e61Var.i(oxa.h1(false, md6.a0(null, null, 2131746612, md6.E(this.u1.a(), ',')), this.y1), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            double d = rd7.w1(this.a).r4.K3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vj0.h();
            sb.append(vj0.f((long) (this.u1.c() * d * 100.0d), "USD", 2, false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override // ny0
    public final boolean Q(float f, float f2) {
        ag0 ag0Var;
        if (!this.x1 || (ag0Var = this.k1) == null || f < ag0Var.getX() || f > ag0Var.getX() + ag0Var.getWidth() || f2 < ag0Var.getY() || f2 > ag0Var.getY() + ag0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // ny0
    public final void a0(float f) {
        super.a0(f);
        z0();
    }

    @Override // ny0
    public final void j0() {
        this.z1 = true;
        z0();
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new ht6(this, (byte) 9), 50L);
    }

    public final void z0() {
        boolean z = this.z1;
        ag0 ag0Var = this.k1;
        boolean z2 = z && !this.L && ag0Var != null && this.b.getY() > ((float) pm.M(32.0f));
        if (this.x1 != z2) {
            this.x1 = z2;
            if (ag0Var != null) {
                ag0Var.setEnabled(z2);
                ag0Var.setClickable(z2);
                qm8.t(ag0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }
}
