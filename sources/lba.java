// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lba extends qy0 {
    public final x08 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final ao k1;
    public final g61 l1;
    public final ao m1;
    public final psb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final ck q1;
    public final ck r1;
    public final ck s1;
    public final ck t1;
    public ck u1;
    public int v1;

    public lba(Context context, nvb nvbVar, int i, ck ckVar, iy9 iy9Var) {
        super(1, nvbVar, context, true);
        this.a = i;
        this.O0 = true;
        this.y = true;
        yr yrVar = qh7.s1(i).n4;
        long max = Math.max(yrVar.q.f(), 10000000L);
        dk dkVar = dk.b;
        this.s1 = ck.j(max, dkVar);
        this.t1 = ck.j(yrVar.r.f(), dkVar);
        long f = yrVar.o.f();
        dk dkVar2 = dk.a;
        this.q1 = ck.h(f, dkVar2);
        this.r1 = ck.h(yrVar.p.f(), dkVar2);
        H(svb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = to9.j(context, 0);
        linearLayout.addView(j, n0f.t(-1, 56, 55, 0, 0, 0, 0));
        ao aoVar = new ao(context, false, false, false);
        this.k1 = aoVar;
        int i2 = svb.G6;
        qwb.U(aoVar, i2, null);
        aoVar.setTextSize(ul.M(20.0f));
        aoVar.setGravity(8388627);
        aoVar.setTypeface(ul.o());
        j.addView(aoVar, n0f.q(-1, -1, 1.0f, yt7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, n0f.l(1.0f, -1, -2));
        x08 x08Var = new x08(context, null);
        this.h1 = x08Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ul.M(42.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        qwb.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        x08Var.setLeftPadding(ul.M(28.0f));
        x08Var.e(editTextBoldCursor);
        x08Var.b(1.0f, ckVar != null && !ckVar.l() ? 1.0f : 0.0f, false);
        x08Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 18));
        x08Var.addView(editTextBoldCursor, n0f.e(-1, -2, 48));
        linearLayout2.addView(x08Var, n0f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        x08Var.addView(imageView, n0f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        x08Var.addView(imageView2, n0f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ao aoVar2 = new ao(context, false, false, false);
        this.m1 = aoVar2;
        int i3 = svb.y6;
        qwb.U(aoVar2, i3, null);
        aoVar2.setTextSize(ul.M(13.0f));
        aoVar2.setGravity(5);
        x08Var.addView(aoVar2, n0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        qwb.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, n0f.t(-1, -2, 55, 33, 4, 33, 0));
        psb psbVar = new psb(context);
        this.n1 = psbVar;
        psbVar.c.setLayoutParams(n0f.d(20, 20.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        psbVar.b(fg6.M0(2131745800, null), fg6.M0(2131745801, null), true, false);
        psbVar.setOnClickListener(new gu8(this, (byte) 23));
        linearLayout2.addView(psbVar, n0f.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, n0f.r(-1, -2, 80));
        g61 i4 = pvb.i(24, nvbVar, context, true);
        this.l1 = i4;
        i4.setOnClickListener(new x39(this, iy9Var, (byte) 12));
        i4.i(fg6.M0(2131745824, null), false, true);
        linearLayout3.addView(i4, n0f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (ckVar != null) {
            z0(ck.j(ckVar.b, ckVar.a), !ckVar.l(), true, false);
        } else {
            z0(ck.j(0L, dkVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new fm6(this, (byte) 13));
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        ul.f3(new lx9(this, (byte) 21), 50L);
    }

    public final ck y0() {
        return this.u1.a == dk.b ? this.t1 : this.r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(ck ckVar, boolean z, boolean z2, boolean z3) {
        int i;
        dk dkVar = dk.b;
        dk dkVar2 = dk.a;
        ck ckVar2 = this.u1;
        int i2 = this.v1;
        this.v1 = 0;
        if (ckVar != null) {
            this.u1 = ckVar;
        } else {
            this.u1 = ck.j(0L, ckVar2.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        ck ckVar3 = this.u1;
        if (j < ckVar3.b) {
            this.v1 |= 4;
        }
        if (!ckVar3.l()) {
            ck ckVar4 = this.u1;
            if ((ckVar4.a == dkVar ? this.s1 : this.q1).b > ckVar4.b) {
                this.v1 |= 2;
            }
        }
        boolean z4 = z2 || ckVar2.a != this.u1.a;
        boolean z5 = z2 || ckVar2.b != this.u1.b;
        boolean z6 = z2 || i2 != this.v1;
        if (z6) {
            this.h1.a((this.v1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.p1;
            ao aoVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            dk dkVar3 = this.u1.a;
            if (dkVar3 == dkVar2) {
                aoVar.c(fg6.M0(2131745795, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (dkVar3 == dkVar) {
                aoVar.c(fg6.M0(2131745794, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            this.n1.c.a(this.u1.a == dkVar, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                imageView2.animate().alpha(this.u1.a == dkVar2 ? 1.0f : 0.0f).scaleX(this.u1.a == dkVar2 ? 1.0f : 0.0f).scaleY(this.u1.a == dkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.u1.a == dkVar ? 1.0f : 0.0f).scaleX(this.u1.a == dkVar ? 1.0f : 0.0f).scaleY(this.u1.a == dkVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.u1.a == dkVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.u1.a == dkVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            x08 x08Var = this.h1;
            int i3 = this.v1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                x08Var.setText(fg6.a0(null, null, 2131745797, objArr));
            } else {
                int i4 = i3 & 2;
                ck ckVar5 = this.u1;
                if (i4 != 0) {
                    ck ckVar6 = ckVar5.a == dkVar ? this.s1 : this.q1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = ckVar6.g();
                    x08Var.setText(fg6.a0(null, null, 2131745796, objArr2));
                } else {
                    x08Var.setText(fg6.M0(ckVar5.a == dkVar2 ? 2131745799 : 2131745798, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            g61 g61Var = this.l1;
            boolean z7 = (this.v1 != 0 || this.u1.b <= 0) ? i : 1;
            if (g61Var.e0 != z7) {
                g61Var.setEnabled(z7);
                g61Var.setClickable(z7);
                if (z3) {
                    er8.s(g61Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    g61Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            yr yrVar = qh7.s1(this.a).n4;
            ck ckVar7 = this.u1;
            dk dkVar4 = ckVar7.a;
            if (dkVar4 == dkVar2) {
                this.j1.setText(ul.U2(fg6.G((int) ck.j((ckVar7.b * yrVar.m.f()) / 1000, ckVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (dkVar4 == dkVar) {
                this.j1.setText(ul.U2(fg6.a0(null, null, 2131745804, ck.j((ckVar7.b * yrVar.n.f()) / 1000, ckVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            dk dkVar5 = this.u1.a;
            int i5 = this.a;
            double d = dkVar5 == dkVar ? qh7.s1(i5).n4.k.i : qh7.s1(i5).n4.D3.i * 1.0E-5d;
            gj0.h();
            sb.append(gj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
