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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class me7 extends dz0 {
    public final hg0 k1;
    public final boolean l1;
    public final boolean m1;
    public final w48 n1;
    public final EditTextBoldCursor o1;
    public final wc p1;
    public final w61 q1;
    public final vo r1;
    public final uk s1;
    public final uk t1;
    public uk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final to2[] y1;
    public boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public me7(Context context, int i, long j, ne7 ne7Var, yv1 yv1Var, ule uleVar, int i2, ubf ubfVar) {
        super(1, uleVar, context, true);
        vk vkVar;
        long j2;
        this.v1 = -1L;
        this.y1 = new to2[1];
        this.m1 = i2;
        this.y = true;
        this.R0 = true;
        boolean z = qe2.z(i, 24, j);
        this.l1 = z;
        long f = mk7.w1(i).r4.e.f();
        vk vkVar2 = vk.a;
        this.s1 = uk.h(f, vkVar2);
        uk h = uk.h(r8.f.f(), vkVar2);
        this.t1 = h;
        if (z) {
            this.k1 = null;
        } else {
            hg0 hg0Var = new hg0(i, uleVar, context);
            this.k1 = hg0Var;
            hg0Var.setScaleX(0.6f);
            hg0Var.setScaleY(0.6f);
            hg0Var.setAlpha(0.0f);
            hg0Var.setEnabled(false);
            hg0Var.setClickable(false);
            this.c.addView(hg0Var, euh.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            u0i.a(hg0Var);
            hg0Var.setOnClickListener(new k00(context, uleVar, (byte) 1));
        }
        F(yle.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = y69.j(context, 0);
        linearLayout.addView(j3, euh.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = yle.A6;
        ane.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(fj6.M0(i2 == 0 ? 2131746609 : 2131746615, null));
        textView.setTypeface(nm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, euh.q(-1, -1, 1.0f, ex7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = yle.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i4, uleVar, mode);
        u0i.a(imageView);
        imageView.setOnClickListener(new cr6(this, (byte) 5));
        j3.addView(imageView, euh.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.o1 = editTextBoldCursor;
        LinearLayout j4 = y69.j(context, 1);
        linearLayout.addView(j4, euh.l(1.0f, -1, -2));
        w48 w48Var = new w48(context, null);
        this.n1 = w48Var;
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(nm.M(42.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        ane.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        w48Var.setLeftPadding(nm.M(28.0f));
        w48Var.e(editTextBoldCursor);
        uk ukVar = ne7Var.a;
        w48Var.b(1.0f, ukVar != null && !ukVar.l() ? 1.0f : 0.0f, false);
        w48Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 14));
        w48Var.addView(editTextBoldCursor, euh.e(-1, -2, 48));
        j4.addView(w48Var, euh.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        w48Var.addView(imageView2, euh.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        vo voVar = new vo(context, false, false, false);
        this.r1 = voVar;
        int i5 = yle.s6;
        ane.U(voVar, i5, null);
        voVar.setTextSize(nm.M(13.0f));
        voVar.setGravity(5);
        w48Var.addView(voVar, euh.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        ane.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, euh.t(-1, -2, 55, 33, 4, 33, 0));
        wc wcVar = new wc(context, (byte) 5);
        this.p1 = wcVar;
        wcVar.setCursorSize(nm.M(20.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setTextSize(1, 17.0f);
        wcVar.setMaxLines(1);
        wcVar.setBackground(null);
        wcVar.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        ane.X(wcVar, i3, null);
        wcVar.setFocusable(false);
        wcVar.setClickable(false);
        wcVar.setEnabled(false);
        w48 w48Var2 = new w48(context, null);
        w48Var2.setText(fj6.M0(2131746607, null));
        w48Var2.e(wcVar);
        w48Var2.addView(wcVar, euh.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        u0i.b(w48Var2, 0.02f, 1.2f);
        w48Var2.setOnClickListener(new l35(this, context, uleVar, (byte) 9));
        j4.addView(w48Var2, euh.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        ane.s(imageView3, i4, uleVar, mode);
        w48Var2.addView(imageView3, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        ane.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131746625, null)));
        spannableStringBuilder.append(' ');
        zt6.v(null, null, 2131746624, new Object[]{Long.valueOf(mk7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, euh.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, euh.r(-1, -2, 80));
        w61 h2 = mob.h(24, uleVar, context, true);
        this.q1 = h2;
        h2.setOnClickListener(new lh1(this, yv1Var, i, context, uleVar, j, ubfVar));
        if (i2 == 1) {
            h2.i(fj6.M0(2131746614, null), false, true);
        }
        linearLayout2.addView(h2, euh.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(fj6.M0(2131746611, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (ukVar != null) {
            vkVar = vkVar2;
            if (ukVar.a == vkVar) {
                C0(uk.j(ukVar.b, vkVar), !ukVar.l(), true, false);
                j2 = ne7Var.b;
                if (this.v1 != j2) {
                    this.v1 = j2;
                    wcVar.setText(B0(j2));
                }
                A0(false);
                this.Q = linearLayout;
                editTextBoldCursor.addTextChangedListener(new i25(this, (byte) 9));
            }
        } else {
            vkVar = vkVar2;
        }
        C0(uk.j(0L, vkVar), false, true, false);
        j2 = ne7Var.b;
        if (this.v1 != j2) {
        }
        A0(false);
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new i25(this, (byte) 9));
    }

    public static String B0(long j) {
        if (j <= 0) {
            return fj6.M0(2131746623, null);
        }
        String x = fj6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void A0(boolean z) {
        boolean z2 = this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0);
        w61 w61Var = this.q1;
        if (w61Var.h0 != z2) {
            w61Var.setEnabled(z2);
            w61Var.setClickable(z2);
            if (z) {
                nu8.t(w61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                w61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }

    public final void C0(uk ukVar, boolean z, boolean z2, boolean z3) {
        int i;
        uk ukVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (ukVar != null) {
            this.u1 = ukVar;
            i = 0;
        } else {
            ukVar = uk.j(0L, vk.a);
            this.u1 = ukVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < ukVar.b) {
            this.w1 = i | 4;
        }
        if (!ukVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        boolean z4 = z2 || ukVar2.b != this.u1.b;
        boolean z5 = z2 || i2 != this.w1;
        if (z5) {
            this.n1.a(this.w1 == 0 ? 0.0f : 1.0f);
            w48 w48Var = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                w48Var.setText(fj6.a0(null, null, 2131743833, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                w48Var.setText(fj6.a0(null, null, 2131743832, this.s1.g()));
            } else {
                w48Var.setText(fj6.M0(2131746608, null));
            }
        }
        if (z4 || z5) {
            w61 w61Var = this.q1;
            if (this.m1) {
                w61Var.i(fj6.M0(2131746614, null), z3, true);
            } else if (this.u1.l()) {
                w61Var.i(fj6.M0(2131746613, null), z3, true);
            } else {
                w61Var.i(l9b.h1(false, fj6.a0(null, null, 2131746612, fj6.E(this.u1.a(), ',')), this.y1), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            double d = mk7.w1(this.a).r4.K3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override // dz0
    public final boolean Q(float f, float f2) {
        hg0 hg0Var;
        if (!this.x1 || (hg0Var = this.k1) == null || f < hg0Var.getX() || f > hg0Var.getX() + hg0Var.getWidth() || f2 < hg0Var.getY() || f2 > hg0Var.getY() + hg0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // dz0
    public final void b0(float f) {
        super.b0(f);
        z0();
    }

    @Override // dz0
    public final void j0() {
        this.z1 = true;
        z0();
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        nm.i3(new yv6(this, (byte) 13), 50L);
    }

    public final void z0() {
        boolean z = this.z1;
        hg0 hg0Var = this.k1;
        boolean z2 = z && !this.L && hg0Var != null && this.b.getY() > ((float) nm.M(32.0f));
        if (this.x1 != z2) {
            this.x1 = z2;
            if (hg0Var != null) {
                hg0Var.setEnabled(z2);
                hg0Var.setClickable(z2);
                nu8.t(hg0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }
}
