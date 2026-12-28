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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gd7 extends dz0 {
    public final hg0 k1;
    public final boolean l1;
    public final boolean m1;
    public final f38 n1;
    public final EditTextBoldCursor o1;
    public final wc p1;
    public final v61 q1;
    public final vo r1;
    public final uk s1;
    public final uk t1;
    public uk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final so2[] y1;
    public boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gd7(Context context, int i, long j, hd7 hd7Var, yv1 yv1Var, wie wieVar, int i2, d8f d8fVar) {
        super(1, wieVar, context, true);
        vk vkVar;
        long j2;
        this.v1 = -1L;
        this.y1 = new so2[1];
        this.m1 = i2;
        this.y = true;
        this.R0 = true;
        boolean z = pe2.z(i, 24, j);
        this.l1 = z;
        long f = gj7.w1(i).r4.e.f();
        vk vkVar2 = vk.a;
        this.s1 = uk.h(f, vkVar2);
        uk h = uk.h(r8.f.f(), vkVar2);
        this.t1 = h;
        if (z) {
            this.k1 = null;
        } else {
            hg0 hg0Var = new hg0(i, wieVar, context);
            this.k1 = hg0Var;
            hg0Var.setScaleX(0.6f);
            hg0Var.setScaleY(0.6f);
            hg0Var.setAlpha(0.0f);
            hg0Var.setEnabled(false);
            hg0Var.setClickable(false);
            this.c.addView(hg0Var, nqh.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            cxh.a(hg0Var);
            hg0Var.setOnClickListener(new k00(context, wieVar, (byte) 1));
        }
        F(aje.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = g59.j(context, 0);
        linearLayout.addView(j3, nqh.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = aje.A6;
        cke.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(ki6.M0(i2 == 0 ? 2131746642 : 2131746648, null));
        textView.setTypeface(nm.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, nqh.q(-1, -1, 1.0f, yv7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = aje.Q5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView, i4, wieVar, mode);
        cxh.a(imageView);
        imageView.setOnClickListener(new hq6(this, (byte) 5));
        j3.addView(imageView, nqh.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.o1 = editTextBoldCursor;
        LinearLayout j4 = g59.j(context, 1);
        linearLayout.addView(j4, nqh.l(1.0f, -1, -2));
        f38 f38Var = new f38(context, null);
        this.n1 = f38Var;
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(nm.M(42.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        cke.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        f38Var.setLeftPadding(nm.M(28.0f));
        f38Var.e(editTextBoldCursor);
        uk ukVar = hd7Var.a;
        f38Var.b(1.0f, ukVar != null && !ukVar.l() ? 1.0f : 0.0f, false);
        f38Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 14));
        f38Var.addView(editTextBoldCursor, nqh.e(-1, -2, 48));
        j4.addView(f38Var, nqh.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        f38Var.addView(imageView2, nqh.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        vo voVar = new vo(context, false, false, false);
        this.r1 = voVar;
        int i5 = aje.s6;
        cke.U(voVar, i5, null);
        voVar.setTextSize(nm.M(13.0f));
        voVar.setGravity(5);
        f38Var.addView(voVar, nqh.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        cke.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, nqh.t(-1, -2, 55, 33, 4, 33, 0));
        wc wcVar = new wc(context, (byte) 5);
        this.p1 = wcVar;
        wcVar.setCursorSize(nm.M(20.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setTextSize(1, 17.0f);
        wcVar.setMaxLines(1);
        wcVar.setBackground(null);
        wcVar.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        cke.X(wcVar, i3, null);
        wcVar.setFocusable(false);
        wcVar.setClickable(false);
        wcVar.setEnabled(false);
        f38 f38Var2 = new f38(context, null);
        f38Var2.setText(ki6.M0(2131746640, null));
        f38Var2.e(wcVar);
        f38Var2.addView(wcVar, nqh.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        cxh.b(f38Var2, 0.02f, 1.2f);
        f38Var2.setOnClickListener(new k35(this, context, wieVar, (byte) 9));
        j4.addView(f38Var2, nqh.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        cke.s(imageView3, i4, wieVar, mode);
        f38Var2.addView(imageView3, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        cke.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131746658, null)));
        spannableStringBuilder.append(' ');
        ss6.v(null, null, 2131746657, new Object[]{Long.valueOf(gj7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, nqh.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, nqh.r(-1, -2, 80));
        v61 h2 = emb.h(24, wieVar, context, true);
        this.q1 = h2;
        h2.setOnClickListener(new kh1(this, yv1Var, i, context, wieVar, j, d8fVar));
        if (i2 == 1) {
            h2.i(ki6.M0(2131746647, null), false, true);
        }
        linearLayout2.addView(h2, nqh.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(ki6.M0(2131746644, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (ukVar != null) {
            vkVar = vkVar2;
            if (ukVar.a == vkVar) {
                C0(uk.j(ukVar.b, vkVar), !ukVar.l(), true, false);
                j2 = hd7Var.b;
                if (this.v1 != j2) {
                    this.v1 = j2;
                    wcVar.setText(B0(j2));
                }
                A0(false);
                this.Q = linearLayout;
                editTextBoldCursor.addTextChangedListener(new h25(this, (byte) 9));
            }
        } else {
            vkVar = vkVar2;
        }
        C0(uk.j(0L, vkVar), false, true, false);
        j2 = hd7Var.b;
        if (this.v1 != j2) {
        }
        A0(false);
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new h25(this, (byte) 9));
    }

    public static String B0(long j) {
        if (j <= 0) {
            return ki6.M0(2131746656, null);
        }
        String x = ki6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void A0(boolean z) {
        boolean z2 = this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0);
        v61 v61Var = this.q1;
        if (v61Var.h0 != z2) {
            v61Var.setEnabled(z2);
            v61Var.setClickable(z2);
            if (z) {
                vs8.t(v61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                v61Var.setAlpha(z2 ? 1.0f : 0.6f);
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
            f38 f38Var = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                f38Var.setText(ki6.a0(null, null, 2131743867, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                f38Var.setText(ki6.a0(null, null, 2131743866, this.s1.g()));
            } else {
                f38Var.setText(ki6.M0(2131746641, null));
            }
        }
        if (z4 || z5) {
            v61 v61Var = this.q1;
            if (this.m1) {
                v61Var.i(ki6.M0(2131746647, null), z3, true);
            } else if (this.u1.l()) {
                v61Var.i(ki6.M0(2131746646, null), z3, true);
            } else {
                v61Var.i(s7b.h1(false, ki6.a0(null, null, 2131746645, ki6.E(this.u1.a(), ',')), this.y1), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            double d = gj7.w1(this.a).r4.I3.i * 1.0E-5d;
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
        nm.i3(new av6(this, (byte) 11), 50L);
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
                vs8.t(hg0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }
}
