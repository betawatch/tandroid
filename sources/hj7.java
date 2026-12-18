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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hj7 extends jz0 {
    public final cg0 k1;
    public final boolean l1;
    public final boolean m1;
    public final l98 n1;
    public final EditTextBoldCursor o1;
    public final uu0 p1;
    public final f71 q1;
    public final ko r1;
    public final jk s1;
    public final jk t1;
    public jk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final mq2[] y1;
    public boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hj7(Context context, int i, long j, ij7 ij7Var, zw1 zw1Var, f6c f6cVar, int i2, yvc yvcVar) {
        super(1, f6cVar, context, true);
        kk kkVar;
        long j2;
        this.v1 = -1L;
        this.y1 = new mq2[1];
        this.m1 = i2;
        this.y = true;
        this.R0 = true;
        boolean z = dg2.z(i, 24, j);
        this.l1 = z;
        long f = ep7.s1(i).q4.e.f();
        kk kkVar2 = kk.a;
        this.s1 = jk.h(f, kkVar2);
        jk h = jk.h(r8.f.f(), kkVar2);
        this.t1 = h;
        if (z) {
            this.k1 = null;
        } else {
            cg0 cg0Var = new cg0(i, f6cVar, context);
            this.k1 = cg0Var;
            cg0Var.setScaleX(0.6f);
            cg0Var.setScaleY(0.6f);
            cg0Var.setAlpha(0.0f);
            cg0Var.setEnabled(false);
            cg0Var.setClickable(false);
            this.c.addView(cg0Var, zdf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            nkf.a(cg0Var);
            cg0Var.setOnClickListener(new b00(context, f6cVar, (byte) 1));
        }
        G(j6c.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout k = le9.k(context, 0);
        linearLayout.addView(k, zdf.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = j6c.A6;
        m7c.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(on6.M0(i2 == 0 ? 2131746684 : 2131746690, null));
        textView.setTypeface(cm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        k.addView(textView, zdf.q(-1, -1, 1.0f, v18.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = j6c.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView, i4, f6cVar, mode);
        nkf.a(imageView);
        imageView.setOnClickListener(new k67(this, (byte) 3));
        k.addView(imageView, zdf.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.o1 = editTextBoldCursor;
        LinearLayout k2 = le9.k(context, 1);
        linearLayout.addView(k2, zdf.l(1.0f, -1, -2));
        l98 l98Var = new l98(context, null);
        this.n1 = l98Var;
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(cm.M(42.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        m7c.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        l98Var.setLeftPadding(cm.M(28.0f));
        l98Var.e(editTextBoldCursor);
        jk jkVar = ij7Var.a;
        l98Var.b(1.0f, jkVar != null && !jkVar.l() ? 1.0f : 0.0f, false);
        l98Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(this, (byte) 14));
        l98Var.addView(editTextBoldCursor, zdf.e(-1, -2, 48));
        k2.addView(l98Var, zdf.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        l98Var.addView(imageView2, zdf.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ko koVar = new ko(context, false, false, false);
        this.r1 = koVar;
        int i5 = j6c.s6;
        m7c.U(koVar, i5, null);
        koVar.setTextSize(cm.M(13.0f));
        koVar.setGravity(5);
        l98Var.addView(koVar, zdf.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        m7c.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        k2.addView(textView2, zdf.t(-1, -2, 55, 33, 4, 33, 0));
        uu0 uu0Var = new uu0(context, (byte) 4);
        this.p1 = uu0Var;
        uu0Var.setCursorSize(cm.M(20.0f));
        uu0Var.setCursorWidth(1.5f);
        uu0Var.setTextSize(1, 17.0f);
        uu0Var.setMaxLines(1);
        uu0Var.setBackground(null);
        uu0Var.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        m7c.X(uu0Var, i3, null);
        uu0Var.setFocusable(false);
        uu0Var.setClickable(false);
        uu0Var.setEnabled(false);
        l98 l98Var2 = new l98(context, null);
        l98Var2.setText(on6.M0(2131746682, null));
        l98Var2.e(uu0Var);
        l98Var2.addView(uu0Var, zdf.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        nkf.b(l98Var2, 0.02f, 1.2f);
        l98Var2.setOnClickListener(new i65(this, context, f6cVar, (byte) 9));
        k2.addView(l98Var2, zdf.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        m7c.s(imageView3, i4, f6cVar, mode);
        l98Var2.addView(imageView3, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        m7c.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131746700, null)));
        spannableStringBuilder.append(' ');
        ny6.t(null, null, 2131746699, new Object[]{Long.valueOf(ep7.s1(i).q4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        k2.addView(textView3, zdf.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, zdf.r(-1, -2, 80));
        f71 f2 = cyb.f(24, f6cVar, context, true);
        this.q1 = f2;
        f2.setOnClickListener(new li1(this, zw1Var, i, context, f6cVar, j, yvcVar));
        if (i2 == 1) {
            f2.i(on6.M0(2131746689, null), false, true);
        }
        linearLayout2.addView(f2, zdf.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(on6.M0(2131746686, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (jkVar != null) {
            kkVar = kkVar2;
            if (jkVar.a == kkVar) {
                B0(jk.j(jkVar.b, kkVar), !jkVar.l(), true, false);
                j2 = ij7Var.b;
                if (this.v1 != j2) {
                    this.v1 = j2;
                    uu0Var.setText(A0(j2));
                }
                y0(false);
                this.Q = linearLayout;
                editTextBoldCursor.addTextChangedListener(new xr6(this, (byte) 3));
            }
        } else {
            kkVar = kkVar2;
        }
        B0(jk.j(0L, kkVar), false, true, false);
        j2 = ij7Var.b;
        if (this.v1 != j2) {
        }
        y0(false);
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new xr6(this, (byte) 3));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return on6.M0(2131746698, null);
        }
        String x = on6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(jk jkVar, boolean z, boolean z2, boolean z3) {
        int i;
        jk jkVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (jkVar != null) {
            this.u1 = jkVar;
            i = 0;
        } else {
            jkVar = jk.j(0L, kk.a);
            this.u1 = jkVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < jkVar.b) {
            this.w1 = i | 4;
        }
        if (!jkVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        boolean z4 = z2 || jkVar2.b != this.u1.b;
        boolean z5 = z2 || i2 != this.w1;
        if (z5) {
            this.n1.a(this.w1 == 0 ? 0.0f : 1.0f);
            l98 l98Var = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                l98Var.setText(on6.a0(null, null, 2131743938, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                l98Var.setText(on6.a0(null, null, 2131743937, this.s1.g()));
            } else {
                l98Var.setText(on6.M0(2131746683, null));
            }
        }
        if (z4 || z5) {
            f71 f71Var = this.q1;
            if (this.m1) {
                f71Var.i(on6.M0(2131746689, null), z3, true);
            } else if (this.u1.l()) {
                f71Var.i(on6.M0(2131746688, null), z3, true);
            } else {
                f71Var.i(fhb.h1(false, on6.a0(null, null, 2131746687, on6.E(this.u1.a(), ',')), this.y1), z3, true);
            }
            y0(z3);
        }
        if (z4) {
            double d = ep7.s1(this.a).q4.C3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            yj0.h();
            sb.append(yj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override // jz0
    public final boolean P(float f, float f2) {
        cg0 cg0Var;
        if (!this.x1 || (cg0Var = this.k1) == null || f < cg0Var.getX() || f > cg0Var.getX() + cg0Var.getWidth() || f2 < cg0Var.getY() || f2 > cg0Var.getY() + cg0Var.getHeight()) {
            return super.P(f, f2);
        }
        return false;
    }

    @Override // jz0
    public final void Z(float f) {
        super.Z(f);
        x0();
    }

    @Override // jz0
    public final void h0() {
        this.z1 = true;
        x0();
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        super.show();
        cm.g3(new vf7(this, (byte) 3), 50L);
    }

    public final void x0() {
        boolean z = this.z1;
        cg0 cg0Var = this.k1;
        boolean z2 = z && !this.L && cg0Var != null && this.b.getY() > ((float) cm.M(32.0f));
        if (this.x1 != z2) {
            this.x1 = z2;
            if (cg0Var != null) {
                cg0Var.setEnabled(z2);
                cg0Var.setClickable(z2);
                wz8.t(cg0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void y0(boolean z) {
        boolean z2 = this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0);
        f71 f71Var = this.q1;
        if (f71Var.h0 != z2) {
            f71Var.setEnabled(z2);
            f71Var.setClickable(z2);
            if (z) {
                wz8.t(f71Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                f71Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
