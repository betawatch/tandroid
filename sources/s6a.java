// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s6a extends nx0 {
    public final hw7 l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final hn o1;
    public final d51 p1;
    public final hn q1;
    public final mnb r1;
    public final ImageView s1;
    public final ImageView t1;
    public final nj u1;
    public final nj v1;
    public final nj w1;
    public final nj x1;
    public nj y1;
    public int z1;

    public s6a(Context context, kqb kqbVar, int i, nj njVar, tw9 tw9Var) {
        super(1, kqbVar, context, true);
        this.a = i;
        this.Q0 = true;
        this.E = true;
        gr grVar = ce7.s1(i).l4;
        long max = Math.max(grVar.q.f(), 10000000L);
        oj ojVar = oj.b;
        this.w1 = nj.j(max, ojVar);
        this.x1 = nj.j(grVar.r.f(), ojVar);
        long f = grVar.o.f();
        oj ojVar2 = oj.a;
        this.u1 = nj.h(f, ojVar2);
        this.v1 = nj.h(grVar.p.f(), ojVar2);
        L(pqb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = ck9.j(context, 0);
        linearLayout.addView(j, que.t(-1, 56, 55, 0, 0, 0, 0));
        hn hnVar = new hn(context, false, false, false);
        this.o1 = hnVar;
        int i2 = pqb.G6;
        nrb.U(hnVar, i2, null);
        hnVar.setTextSize(gl.M(20.0f));
        hnVar.setGravity(8388627);
        hnVar.setTypeface(gl.o());
        j.addView(hnVar, que.q(-1, -1, 1.0f, ep7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, que.l(1.0f, -1, -2));
        hw7 hw7Var = new hw7(context, null);
        this.l1 = hw7Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(42.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        nrb.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        hw7Var.setLeftPadding(gl.M(28.0f));
        hw7Var.e(editTextBoldCursor);
        hw7Var.b(1.0f, njVar != null && !njVar.l() ? 1.0f : 0.0f, false);
        hw7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ts0(this, (byte) 18));
        hw7Var.addView(editTextBoldCursor, que.e(-1, -2, 48));
        linearLayout2.addView(hw7Var, que.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        hw7Var.addView(imageView, que.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.t1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        hw7Var.addView(imageView2, que.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        hn hnVar2 = new hn(context, false, false, false);
        this.q1 = hnVar2;
        int i3 = pqb.y6;
        nrb.U(hnVar2, i3, null);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setGravity(5);
        hw7Var.addView(hnVar2, que.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n1 = textView;
        nrb.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, que.t(-1, -2, 55, 33, 4, 33, 0));
        mnb mnbVar = new mnb(context);
        this.r1 = mnbVar;
        mnbVar.c.setLayoutParams(que.d(20, 20.0f, (sc6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        mnbVar.b(sc6.M0(2131745847, null), sc6.M0(2131745848, null), true, false);
        mnbVar.setOnClickListener(new up8(this, (byte) 22));
        linearLayout2.addView(mnbVar, que.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, que.r(-1, -2, 80));
        d51 i4 = mqb.i(24, kqbVar, context, true);
        this.p1 = i4;
        i4.setOnClickListener(new sz8(this, tw9Var, (byte) 11));
        i4.i(sc6.M0(2131745870, null), false, true);
        linearLayout3.addView(i4, que.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (njVar != null) {
            F0(nj.j(njVar.b, njVar.a), !njVar.l(), true, false);
        } else {
            F0(nj.j(0L, ojVar2), false, true, false);
        }
        this.O = linearLayout;
        editTextBoldCursor.addTextChangedListener(new si6(this, (byte) 13));
    }

    public final nj E0() {
        return this.y1.a == oj.b ? this.x1 : this.v1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(nj njVar, boolean z, boolean z2, boolean z3) {
        int i;
        oj ojVar = oj.b;
        oj ojVar2 = oj.a;
        nj njVar2 = this.y1;
        int i2 = this.z1;
        this.z1 = 0;
        if (njVar != null) {
            this.y1 = njVar;
        } else {
            this.y1 = nj.j(0L, njVar2.a);
            this.z1 |= 1;
        }
        long j = E0().b;
        nj njVar3 = this.y1;
        if (j < njVar3.b) {
            this.z1 |= 4;
        }
        if (!njVar3.l()) {
            nj njVar4 = this.y1;
            if ((njVar4.a == ojVar ? this.w1 : this.u1).b > njVar4.b) {
                this.z1 |= 2;
            }
        }
        boolean z4 = z2 || njVar2.a != this.y1.a;
        boolean z5 = z2 || njVar2.b != this.y1.b;
        boolean z6 = z2 || i2 != this.z1;
        if (z6) {
            this.l1.a((this.z1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.t1;
            hn hnVar = this.o1;
            EditTextBoldCursor editTextBoldCursor = this.m1;
            i = 0;
            oj ojVar3 = this.y1.a;
            if (ojVar3 == ojVar2) {
                hnVar.c(sc6.M0(2131745842, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(E0().a()).length())});
            } else if (ojVar3 == ojVar) {
                hnVar.c(sc6.M0(2131745841, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(E0().a()).length() + 3)});
            }
            this.r1.c.a(this.y1.a == ojVar, z3);
            ImageView imageView2 = this.s1;
            if (z3) {
                imageView2.animate().alpha(this.y1.a == ojVar2 ? 1.0f : 0.0f).scaleX(this.y1.a == ojVar2 ? 1.0f : 0.0f).scaleY(this.y1.a == ojVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.y1.a == ojVar ? 1.0f : 0.0f).scaleX(this.y1.a == ojVar ? 1.0f : 0.0f).scaleY(this.y1.a == ojVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.y1.a == ojVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.y1.a == ojVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            hw7 hw7Var = this.l1;
            int i3 = this.z1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = E0().g();
                hw7Var.setText(sc6.a0(null, null, 2131745844, objArr));
            } else {
                int i4 = i3 & 2;
                nj njVar5 = this.y1;
                if (i4 != 0) {
                    nj njVar6 = njVar5.a == ojVar ? this.w1 : this.u1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = njVar6.g();
                    hw7Var.setText(sc6.a0(null, null, 2131745843, objArr2));
                } else {
                    hw7Var.setText(sc6.M0(njVar5.a == ojVar2 ? 2131745846 : 2131745845, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            d51 d51Var = this.p1;
            boolean z7 = (this.z1 != 0 || this.y1.b <= 0) ? i : 1;
            if (d51Var.e0 != z7) {
                d51Var.setEnabled(z7);
                d51Var.setClickable(z7);
                if (z3) {
                    km8.s(d51Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    d51Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            gr grVar = ce7.s1(this.a).l4;
            nj njVar7 = this.y1;
            oj ojVar4 = njVar7.a;
            if (ojVar4 == ojVar2) {
                this.n1.setText(gl.T2(sc6.G((int) nj.j((njVar7.b * grVar.m.f()) / 1000, njVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ojVar4 == ojVar) {
                this.n1.setText(gl.T2(sc6.a0(null, null, 2131745851, nj.j((njVar7.b * grVar.n.f()) / 1000, njVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            oj ojVar5 = this.y1.a;
            int i5 = this.a;
            double d = ojVar5 == ojVar ? ce7.s1(i5).l4.k.i : ce7.s1(i5).l4.A3.i * 1.0E-5d;
            di0.h();
            sb.append(di0.f("USD", 2, (long) (this.y1.c() * d * 100.0d), false));
            this.q1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.y1.b();
            this.m1.setText(b);
            this.m1.setSelection(b.length());
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        gl.e3(new jz9(this, (byte) 13), 50L);
    }
}
