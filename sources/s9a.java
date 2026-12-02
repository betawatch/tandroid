// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s9a extends ky0 {
    public final iz7 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final un k1;
    public final a61 l1;
    public final un m1;
    public final vqb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final vj q1;
    public final vj r1;
    public final vj s1;
    public final vj t1;
    public vj u1;
    public int v1;

    public s9a(Context context, stb stbVar, int i, vj vjVar, pw9 pw9Var) {
        super(1, stbVar, context, true);
        this.a = i;
        this.O0 = true;
        this.y = true;
        sr srVar = zg7.s1(i).l4;
        long max = Math.max(srVar.q.f(), 10000000L);
        wj wjVar = wj.b;
        this.s1 = vj.j(max, wjVar);
        this.t1 = vj.j(srVar.r.f(), wjVar);
        long f = srVar.o.f();
        wj wjVar2 = wj.a;
        this.q1 = vj.h(f, wjVar2);
        this.r1 = vj.h(srVar.p.f(), wjVar2);
        I(xtb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dn9.j(context, 0);
        linearLayout.addView(j, tye.t(-1, 56, 55, 0, 0, 0, 0));
        un unVar = new un(context, false, false, false);
        this.k1 = unVar;
        int i2 = xtb.G6;
        vub.U(unVar, i2, null);
        unVar.setTextSize(ol.M(20.0f));
        unVar.setGravity(8388627);
        unVar.setTypeface(ol.o());
        j.addView(unVar, tye.q(-1, -1, 1.0f, es7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, tye.l(1.0f, -1, -2));
        iz7 iz7Var = new iz7(context, null);
        this.h1 = iz7Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ol.M(42.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        vub.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        iz7Var.setLeftPadding(ol.M(28.0f));
        iz7Var.e(editTextBoldCursor);
        iz7Var.b(1.0f, vjVar != null && !vjVar.l() ? 1.0f : 0.0f, false);
        iz7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(this, (byte) 18));
        iz7Var.addView(editTextBoldCursor, tye.e(-1, -2, 48));
        linearLayout2.addView(iz7Var, tye.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        iz7Var.addView(imageView, tye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        iz7Var.addView(imageView2, tye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        un unVar2 = new un(context, false, false, false);
        this.m1 = unVar2;
        int i3 = xtb.y6;
        vub.U(unVar2, i3, null);
        unVar2.setTextSize(ol.M(13.0f));
        unVar2.setGravity(5);
        iz7Var.addView(unVar2, tye.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        vub.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, tye.t(-1, -2, 55, 33, 4, 33, 0));
        vqb vqbVar = new vqb(context);
        this.n1 = vqbVar;
        vqbVar.c.setLayoutParams(tye.d(20, 20.0f, (pf6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        vqbVar.b(pf6.M0(2131745842, null), pf6.M0(2131745843, null), true, false);
        vqbVar.setOnClickListener(new xs8(this, (byte) 22));
        linearLayout2.addView(vqbVar, tye.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, tye.r(-1, -2, 80));
        a61 i4 = utb.i(24, stbVar, context, true);
        this.l1 = i4;
        i4.setOnClickListener(new w29(this, pw9Var, (byte) 11));
        i4.i(pf6.M0(2131745865, null), false, true);
        linearLayout3.addView(i4, tye.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (vjVar != null) {
            z0(vj.j(vjVar.b, vjVar.a), !vjVar.l(), true, false);
        } else {
            z0(vj.j(0L, wjVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new pl6(this, (byte) 13));
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        ol.e3(new f1a(this, (byte) 16), 50L);
    }

    public final vj y0() {
        return this.u1.a == wj.b ? this.t1 : this.r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(vj vjVar, boolean z, boolean z2, boolean z3) {
        int i;
        wj wjVar = wj.b;
        wj wjVar2 = wj.a;
        vj vjVar2 = this.u1;
        int i2 = this.v1;
        this.v1 = 0;
        if (vjVar != null) {
            this.u1 = vjVar;
        } else {
            this.u1 = vj.j(0L, vjVar2.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        vj vjVar3 = this.u1;
        if (j < vjVar3.b) {
            this.v1 |= 4;
        }
        if (!vjVar3.l()) {
            vj vjVar4 = this.u1;
            if ((vjVar4.a == wjVar ? this.s1 : this.q1).b > vjVar4.b) {
                this.v1 |= 2;
            }
        }
        boolean z4 = z2 || vjVar2.a != this.u1.a;
        boolean z5 = z2 || vjVar2.b != this.u1.b;
        boolean z6 = z2 || i2 != this.v1;
        if (z6) {
            this.h1.a((this.v1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.p1;
            un unVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            wj wjVar3 = this.u1.a;
            if (wjVar3 == wjVar2) {
                unVar.c(pf6.M0(2131745837, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (wjVar3 == wjVar) {
                unVar.c(pf6.M0(2131745836, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            this.n1.c.a(this.u1.a == wjVar, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                imageView2.animate().alpha(this.u1.a == wjVar2 ? 1.0f : 0.0f).scaleX(this.u1.a == wjVar2 ? 1.0f : 0.0f).scaleY(this.u1.a == wjVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.u1.a == wjVar ? 1.0f : 0.0f).scaleX(this.u1.a == wjVar ? 1.0f : 0.0f).scaleY(this.u1.a == wjVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.u1.a == wjVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.u1.a == wjVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            iz7 iz7Var = this.h1;
            int i3 = this.v1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                iz7Var.setText(pf6.a0(null, null, 2131745839, objArr));
            } else {
                int i4 = i3 & 2;
                vj vjVar5 = this.u1;
                if (i4 != 0) {
                    vj vjVar6 = vjVar5.a == wjVar ? this.s1 : this.q1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = vjVar6.g();
                    iz7Var.setText(pf6.a0(null, null, 2131745838, objArr2));
                } else {
                    iz7Var.setText(pf6.M0(vjVar5.a == wjVar2 ? 2131745841 : 2131745840, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            a61 a61Var = this.l1;
            boolean z7 = (this.v1 != 0 || this.u1.b <= 0) ? i : 1;
            if (a61Var.e0 != z7) {
                a61Var.setEnabled(z7);
                a61Var.setClickable(z7);
                if (z3) {
                    op8.s(a61Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    a61Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            sr srVar = zg7.s1(this.a).l4;
            vj vjVar7 = this.u1;
            wj wjVar4 = vjVar7.a;
            if (wjVar4 == wjVar2) {
                this.j1.setText(ol.T2(pf6.G((int) vj.j((vjVar7.b * srVar.m.f()) / 1000, vjVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (wjVar4 == wjVar) {
                this.j1.setText(ol.T2(pf6.a0(null, null, 2131745846, vj.j((vjVar7.b * srVar.n.f()) / 1000, vjVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            wj wjVar5 = this.u1.a;
            int i5 = this.a;
            double d = wjVar5 == wjVar ? zg7.s1(i5).l4.k.i : zg7.s1(i5).l4.B3.i * 1.0E-5d;
            aj0.h();
            sb.append(aj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
