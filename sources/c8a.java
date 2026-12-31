// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c8a extends sy0 {
    public final m08 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final xo n1;
    public final k61 o1;
    public final xo p1;
    public final wre q1;
    public final ImageView r1;
    public final ImageView s1;
    public final wk t1;
    public final wk u1;
    public final wk v1;
    public final wk w1;
    public wk x1;
    public int y1;

    public c8a(Context context, wue wueVar, int i, wk wkVar, li9 li9Var) {
        super(1, wueVar, context, true);
        this.a = i;
        this.R0 = true;
        this.y = true;
        us usVar = gg7.w1(i).r4;
        long max = Math.max(usVar.q.f(), 10000000L);
        xk xkVar = xk.b;
        this.v1 = wk.j(max, xkVar);
        this.w1 = wk.j(usVar.r.f(), xkVar);
        long f = usVar.o.f();
        xk xkVar2 = xk.a;
        this.t1 = wk.h(f, xkVar2);
        this.u1 = wk.h(usVar.p.f(), xkVar2);
        F(ave.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dd8.j(context, 0);
        linearLayout.addView(j, g2i.t(-1, 56, 55, 0, 0, 0, 0));
        xo xoVar = new xo(context, false, false, false);
        this.n1 = xoVar;
        int i2 = ave.A6;
        bwe.U(xoVar, i2, null);
        xoVar.setTextSize(pm.M(20.0f));
        xoVar.setGravity(8388627);
        xoVar.setTypeface(pm.o());
        j.addView(xoVar, g2i.q(-1, -1, 1.0f, ws7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, g2i.l(1.0f, -1, -2));
        m08 m08Var = new m08(context, null);
        this.k1 = m08Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pm.M(42.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        bwe.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        m08Var.setLeftPadding(pm.M(28.0f));
        m08Var.e(editTextBoldCursor);
        m08Var.b(1.0f, wkVar != null && !wkVar.l() ? 1.0f : 0.0f, false);
        m08Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new au0(this, (byte) 18));
        m08Var.addView(editTextBoldCursor, g2i.e(-1, -2, 48));
        linearLayout2.addView(m08Var, g2i.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        m08Var.addView(imageView, g2i.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        m08Var.addView(imageView2, g2i.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.p1 = xoVar2;
        int i3 = ave.s6;
        bwe.U(xoVar2, i3, null);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setGravity(5);
        m08Var.addView(xoVar2, g2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        bwe.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, g2i.t(-1, -2, 55, 33, 4, 33, 0));
        wre wreVar = new wre(context);
        this.q1 = wreVar;
        wreVar.c.setLayoutParams(g2i.d(20, 20.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        wreVar.b(rf6.M0(2131745656, null), rf6.M0(2131745657, null), true, false);
        wreVar.setOnClickListener(new bo8(this, (byte) 29));
        linearLayout2.addView(wreVar, g2i.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, g2i.r(-1, -2, 80));
        k61 i4 = loa.i(24, wueVar, context, true);
        this.o1 = i4;
        i4.setOnClickListener(new su8(this, li9Var, (byte) 12));
        i4.i(rf6.M0(2131745680, null), false, true);
        linearLayout3.addView(i4, g2i.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (wkVar != null) {
            z0(wk.j(wkVar.b, wkVar.a), !wkVar.l(), true, false);
        } else {
            z0(wk.j(0L, xkVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 27));
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new d5a(this, (byte) 6), 50L);
    }

    public final wk y0() {
        return this.x1.a == xk.b ? this.w1 : this.u1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(wk wkVar, boolean z, boolean z2, boolean z3) {
        int i;
        xk xkVar = xk.b;
        xk xkVar2 = xk.a;
        wk wkVar2 = this.x1;
        int i2 = this.y1;
        this.y1 = 0;
        if (wkVar != null) {
            this.x1 = wkVar;
        } else {
            this.x1 = wk.j(0L, wkVar2.a);
            this.y1 |= 1;
        }
        long j = y0().b;
        wk wkVar3 = this.x1;
        if (j < wkVar3.b) {
            this.y1 |= 4;
        }
        if (!wkVar3.l()) {
            wk wkVar4 = this.x1;
            if ((wkVar4.a == xkVar ? this.v1 : this.t1).b > wkVar4.b) {
                this.y1 |= 2;
            }
        }
        boolean z4 = z2 || wkVar2.a != this.x1.a;
        boolean z5 = z2 || wkVar2.b != this.x1.b;
        boolean z6 = z2 || i2 != this.y1;
        if (z6) {
            this.k1.a((this.y1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.s1;
            xo xoVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            xk xkVar3 = this.x1.a;
            if (xkVar3 == xkVar2) {
                xoVar.c(rf6.M0(2131745651, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (xkVar3 == xkVar) {
                xoVar.c(rf6.M0(2131745650, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            this.q1.c.a(this.x1.a == xkVar, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                imageView2.animate().alpha(this.x1.a == xkVar2 ? 1.0f : 0.0f).scaleX(this.x1.a == xkVar2 ? 1.0f : 0.0f).scaleY(this.x1.a == xkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.x1.a == xkVar ? 1.0f : 0.0f).scaleX(this.x1.a == xkVar ? 1.0f : 0.0f).scaleY(this.x1.a == xkVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.x1.a == xkVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.x1.a == xkVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            m08 m08Var = this.k1;
            int i3 = this.y1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                m08Var.setText(rf6.a0(null, null, 2131745653, objArr));
            } else {
                int i4 = i3 & 2;
                wk wkVar5 = this.x1;
                if (i4 != 0) {
                    wk wkVar6 = wkVar5.a == xkVar ? this.v1 : this.t1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = wkVar6.g();
                    m08Var.setText(rf6.a0(null, null, 2131745652, objArr2));
                } else {
                    m08Var.setText(rf6.M0(wkVar5.a == xkVar2 ? 2131745655 : 2131745654, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            k61 k61Var = this.o1;
            boolean z7 = (this.y1 != 0 || this.x1.b <= 0) ? i : 1;
            if (k61Var.h0 != z7) {
                k61Var.setEnabled(z7);
                k61Var.setClickable(z7);
                if (z3) {
                    qp8.t(k61Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    k61Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            us usVar = gg7.w1(this.a).r4;
            wk wkVar7 = this.x1;
            xk xkVar4 = wkVar7.a;
            if (xkVar4 == xkVar2) {
                this.m1.setText(pm.X2(rf6.G((int) wk.j((wkVar7.b * usVar.m.f()) / 1000, wkVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (xkVar4 == xkVar) {
                this.m1.setText(pm.X2(rf6.a0(null, null, 2131745660, wk.j((wkVar7.b * usVar.n.f()) / 1000, wkVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            xk xkVar5 = this.x1.a;
            int i5 = this.a;
            double d = xkVar5 == xkVar ? gg7.w1(i5).r4.k.i : gg7.w1(i5).r4.K3.i * 1.0E-5d;
            wj0.h();
            sb.append(wj0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
            this.p1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.x1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }
}
