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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pb7 extends ly0 {
    public final gf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final q08 k1;
    public final EditTextBoldCursor l1;
    public final wt0 m1;
    public final b61 n1;
    public final vn o1;
    public final wj p1;
    public final wj q1;
    public wj r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final no2[] v1;
    public boolean w1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pb7(Context context, int i, long j, qb7 qb7Var, bw1 bw1Var, hvb hvbVar, int i2, fkc fkcVar) {
        super(1, hvbVar, context, true);
        xj xjVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new no2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = ne2.z(i, 24, j);
        this.i1 = z;
        long f = kh7.s1(i).n4.e.f();
        xj xjVar2 = xj.a;
        this.p1 = wj.h(f, xjVar2);
        wj h = wj.h(r8.f.f(), xjVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            gf0 gf0Var = new gf0(i, hvbVar, context);
            this.h1 = gf0Var;
            gf0Var.setScaleX(0.6f);
            gf0Var.setScaleY(0.6f);
            gf0Var.setAlpha(0.0f);
            gf0Var.setEnabled(false);
            gf0Var.setClickable(false);
            this.c.addView(gf0Var, j0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            x6f.a(gf0Var);
            gf0Var.setOnClickListener(new kz(context, hvbVar, (byte) 1));
        }
        H(lvb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i3 = io9.i(context, 0);
        linearLayout.addView(i3, j0f.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i4 = lvb.G6;
        jwb.X(textView, i4, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(ag6.M0(i2 == 0 ? 2131746752 : 2131746758, null));
        textView.setTypeface(pl.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        i3.addView(textView, j0f.q(-1, -1, 1.0f, rt7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i5 = lvb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView, i5, hvbVar, mode);
        x6f.a(imageView);
        imageView.setOnClickListener(new ve5(this, (byte) 29));
        i3.addView(imageView, j0f.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout i6 = io9.i(context, 1);
        linearLayout.addView(i6, j0f.l(1.0f, -1, -2));
        q08 q08Var = new q08(context, null);
        this.k1 = q08Var;
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pl.M(42.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        jwb.X(editTextBoldCursor, i4, null);
        editTextBoldCursor.requestFocus();
        q08Var.setLeftPadding(pl.M(28.0f));
        q08Var.e(editTextBoldCursor);
        wj wjVar = qb7Var.a;
        q08Var.b(1.0f, wjVar != null && !wjVar.l() ? 1.0f : 0.0f, false);
        q08Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new st0(this, (byte) 14));
        q08Var.addView(editTextBoldCursor, j0f.e(-1, -2, 48));
        i6.addView(q08Var, j0f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        q08Var.addView(imageView2, j0f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        vn vnVar = new vn(context, false, false, false);
        this.o1 = vnVar;
        int i7 = lvb.y6;
        jwb.U(vnVar, i7, null);
        vnVar.setTextSize(pl.M(13.0f));
        vnVar.setGravity(5);
        q08Var.addView(vnVar, j0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        jwb.X(textView2, i7, null);
        textView2.setTextSize(1, 13.0f);
        i6.addView(textView2, j0f.t(-1, -2, 55, 33, 4, 33, 0));
        wt0 wt0Var = new wt0(context, (byte) 4);
        this.m1 = wt0Var;
        wt0Var.setCursorSize(pl.M(20.0f));
        wt0Var.setCursorWidth(1.5f);
        wt0Var.setTextSize(1, 17.0f);
        wt0Var.setMaxLines(1);
        wt0Var.setBackground(null);
        wt0Var.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        jwb.X(wt0Var, i4, null);
        wt0Var.setFocusable(false);
        wt0Var.setClickable(false);
        wt0Var.setEnabled(false);
        q08 q08Var2 = new q08(context, null);
        q08Var2.setText(ag6.M0(2131746750, null));
        q08Var2.e(wt0Var);
        q08Var2.addView(wt0Var, j0f.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        x6f.b(q08Var2, 0.02f, 1.2f);
        q08Var2.setOnClickListener(new d05(this, context, hvbVar, (byte) 9));
        i6.addView(q08Var2, j0f.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        jwb.s(imageView3, i5, hvbVar, mode);
        q08Var2.addView(imageView3, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        jwb.X(textView3, i7, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) pl.U2(ag6.M0(2131746768, null)));
        spannableStringBuilder.append(' ');
        wx6.t(null, null, 2131746767, new Object[]{Long.valueOf(kh7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        i6.addView(textView3, j0f.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, j0f.r(-1, -2, 80));
        b61 i8 = wub.i(24, hvbVar, context, true);
        this.n1 = i8;
        i8.setOnClickListener(new gh1(this, bw1Var, i, context, hvbVar, j, fkcVar));
        if (i2 == 1) {
            i8.i(ag6.M0(2131746757, null), false, true);
        }
        linearLayout2.addView(i8, j0f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(ag6.M0(2131746754, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (wjVar != null) {
            xjVar = xjVar2;
            if (wjVar.a == xjVar) {
                B0(wj.j(wjVar.b, xjVar), !wjVar.l(), true, false);
                j2 = qb7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    wt0Var.setText(A0(j2));
                }
                z0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new am6(this, (byte) 1));
            }
        } else {
            xjVar = xjVar2;
        }
        B0(wj.j(0L, xjVar), false, true, false);
        j2 = qb7Var.b;
        if (this.s1 != j2) {
        }
        z0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new am6(this, (byte) 1));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return ag6.M0(2131746766, null);
        }
        String x = ag6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(wj wjVar, boolean z, boolean z2, boolean z3) {
        int i;
        wj wjVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (wjVar != null) {
            this.r1 = wjVar;
            i = 0;
        } else {
            wjVar = wj.j(0L, xj.a);
            this.r1 = wjVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < wjVar.b) {
            this.t1 = i | 4;
        }
        if (!wjVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        boolean z4 = z2 || wjVar2.b != this.r1.b;
        boolean z5 = z2 || i2 != this.t1;
        if (z5) {
            this.k1.a(this.t1 == 0 ? 0.0f : 1.0f);
            q08 q08Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                q08Var.setText(ag6.a0(null, null, 2131744012, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                q08Var.setText(ag6.a0(null, null, 2131744011, this.p1.g()));
            } else {
                q08Var.setText(ag6.M0(2131746751, null));
            }
        }
        if (z4 || z5) {
            b61 b61Var = this.n1;
            if (this.j1) {
                b61Var.i(ag6.M0(2131746757, null), z3, true);
            } else if (this.r1.l()) {
                b61Var.i(ag6.M0(2131746756, null), z3, true);
            } else {
                b61Var.i(t6b.Z0(false, ag6.a0(null, null, 2131746755, ag6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = kh7.s1(this.a).n4.D3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            bj0.h();
            sb.append(bj0.f("USD", 2, (long) (this.r1.c() * d * 100.0d), false));
            this.o1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.r1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // ly0
    public final boolean R(float f, float f2) {
        gf0 gf0Var;
        if (!this.u1 || (gf0Var = this.h1) == null || f < gf0Var.getX() || f > gf0Var.getX() + gf0Var.getWidth() || f2 < gf0Var.getY() || f2 > gf0Var.getY() + gf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // ly0
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override // ly0
    public final void i0() {
        this.w1 = true;
        y0();
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        pl.f3(new ob7(this, (byte) 0), 50L);
    }

    public final void y0() {
        boolean z = this.w1;
        gf0 gf0Var = this.h1;
        boolean z2 = z && !this.I && gf0Var != null && this.b.getY() > ((float) pl.M(32.0f));
        if (this.u1 != z2) {
            this.u1 = z2;
            if (gf0Var != null) {
                gf0Var.setEnabled(z2);
                gf0Var.setClickable(z2);
                xq8.s(gf0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2 = this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0);
        b61 b61Var = this.n1;
        if (b61Var.e0 != z2) {
            b61Var.setEnabled(z2);
            b61Var.setClickable(z2);
            if (z) {
                xq8.s(b61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                b61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
