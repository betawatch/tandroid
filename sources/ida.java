// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ida extends vy0 {
    public final b38 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final jo k1;
    public final o61 l1;
    public final jo m1;
    public final fvb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final ik q1;
    public final ik r1;
    public final ik s1;
    public final ik t1;
    public ik u1;
    public int v1;

    public ida(Context context, cyb cybVar, int i, ik ikVar, wo9 wo9Var) {
        super(1, cybVar, context, true);
        this.a = i;
        this.O0 = true;
        this.y = true;
        gs gsVar = oj7.s1(i).n4;
        long max = Math.max(gsVar.q.f(), 10000000L);
        jk jkVar = jk.b;
        this.s1 = ik.j(max, jkVar);
        this.t1 = ik.j(gsVar.r.f(), jkVar);
        long f = gsVar.o.f();
        jk jkVar2 = jk.a;
        this.q1 = ik.h(f, jkVar2);
        this.r1 = ik.h(gsVar.p.f(), jkVar2);
        I(gyb.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i2 = ss9.i(context, 0);
        linearLayout.addView(i2, l3f.t(-1, 56, 55, 0, 0, 0, 0));
        jo joVar = new jo(context, false, false, false);
        this.k1 = joVar;
        int i3 = gyb.A6;
        izb.U(joVar, i3, null);
        joVar.setTextSize(bm.M(20.0f));
        joVar.setGravity(8388627);
        joVar.setTypeface(bm.o());
        i2.addView(joVar, l3f.q(-1, -1, 1.0f, uv7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, l3f.l(1.0f, -1, -2));
        b38 b38Var = new b38(context, null);
        this.h1 = b38Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(42.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        izb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        b38Var.setLeftPadding(bm.M(28.0f));
        b38Var.e(editTextBoldCursor);
        b38Var.b(1.0f, ikVar != null && !ikVar.l() ? 1.0f : 0.0f, false);
        b38Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 18));
        b38Var.addView(editTextBoldCursor, l3f.e(-1, -2, 48));
        linearLayout2.addView(b38Var, l3f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        b38Var.addView(imageView, l3f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        b38Var.addView(imageView2, l3f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        jo joVar2 = new jo(context, false, false, false);
        this.m1 = joVar2;
        int i4 = gyb.s6;
        izb.U(joVar2, i4, null);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setGravity(5);
        b38Var.addView(joVar2, l3f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        izb.X(textView, i4, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, l3f.t(-1, -2, 55, 33, 4, 33, 0));
        fvb fvbVar = new fvb(context);
        this.n1 = fvbVar;
        fvbVar.c.setLayoutParams(l3f.d(20, 20.0f, (ki6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        fvbVar.b(ki6.M0(2131745767, null), ki6.M0(2131745768, null), true, false);
        fvbVar.setOnClickListener(new su8(this, (byte) 26));
        linearLayout2.addView(fvbVar, l3f.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, l3f.r(-1, -2, 80));
        o61 i5 = n4c.i(24, cybVar, context, true);
        this.l1 = i5;
        i5.setOnClickListener(new ny8(this, wo9Var, (byte) 13));
        i5.i(ki6.M0(2131745791, null), false, true);
        linearLayout3.addView(i5, l3f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (ikVar != null) {
            z0(ik.j(ikVar.b, ikVar.a), !ikVar.l(), true, false);
        } else {
            z0(ik.j(0L, jkVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new sm6(this, (byte) 15));
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        bm.g3(new du9(this, (byte) 29), 50L);
    }

    public final ik y0() {
        return this.u1.a == jk.b ? this.t1 : this.r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(ik ikVar, boolean z, boolean z2, boolean z3) {
        int i;
        jk jkVar = jk.b;
        jk jkVar2 = jk.a;
        ik ikVar2 = this.u1;
        int i2 = this.v1;
        this.v1 = 0;
        if (ikVar != null) {
            this.u1 = ikVar;
        } else {
            this.u1 = ik.j(0L, ikVar2.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        ik ikVar3 = this.u1;
        if (j < ikVar3.b) {
            this.v1 |= 4;
        }
        if (!ikVar3.l()) {
            ik ikVar4 = this.u1;
            if ((ikVar4.a == jkVar ? this.s1 : this.q1).b > ikVar4.b) {
                this.v1 |= 2;
            }
        }
        boolean z4 = z2 || ikVar2.a != this.u1.a;
        boolean z5 = z2 || ikVar2.b != this.u1.b;
        boolean z6 = z2 || i2 != this.v1;
        if (z6) {
            this.h1.a((this.v1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.p1;
            jo joVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            jk jkVar3 = this.u1.a;
            if (jkVar3 == jkVar2) {
                joVar.c(ki6.M0(2131745762, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (jkVar3 == jkVar) {
                joVar.c(ki6.M0(2131745761, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            this.n1.c.a(this.u1.a == jkVar, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                imageView2.animate().alpha(this.u1.a == jkVar2 ? 1.0f : 0.0f).scaleX(this.u1.a == jkVar2 ? 1.0f : 0.0f).scaleY(this.u1.a == jkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.u1.a == jkVar ? 1.0f : 0.0f).scaleX(this.u1.a == jkVar ? 1.0f : 0.0f).scaleY(this.u1.a == jkVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.u1.a == jkVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.u1.a == jkVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            b38 b38Var = this.h1;
            int i3 = this.v1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                b38Var.setText(ki6.a0(null, null, 2131745764, objArr));
            } else {
                int i4 = i3 & 2;
                ik ikVar5 = this.u1;
                if (i4 != 0) {
                    ik ikVar6 = ikVar5.a == jkVar ? this.s1 : this.q1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = ikVar6.g();
                    b38Var.setText(ki6.a0(null, null, 2131745763, objArr2));
                } else {
                    b38Var.setText(ki6.M0(ikVar5.a == jkVar2 ? 2131745766 : 2131745765, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            o61 o61Var = this.l1;
            boolean z7 = (this.v1 != 0 || this.u1.b <= 0) ? i : 1;
            if (o61Var.e0 != z7) {
                o61Var.setEnabled(z7);
                o61Var.setClickable(z7);
                if (z3) {
                    ft8.t(o61Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    o61Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            gs gsVar = oj7.s1(this.a).n4;
            ik ikVar7 = this.u1;
            jk jkVar4 = ikVar7.a;
            if (jkVar4 == jkVar2) {
                this.j1.setText(bm.V2(ki6.G((int) ik.j((ikVar7.b * gsVar.m.f()) / 1000, ikVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (jkVar4 == jkVar) {
                this.j1.setText(bm.V2(ki6.a0(null, null, 2131745771, ik.j((ikVar7.b * gsVar.n.f()) / 1000, ikVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar5 = this.u1.a;
            int i5 = this.a;
            double d = jkVar5 == jkVar ? oj7.s1(i5).n4.k.i : oj7.s1(i5).n4.B3.i * 1.0E-5d;
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
