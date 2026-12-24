// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uma extends i01 {
    public final ab8 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final kp n1;
    public final f81 o1;
    public final kp p1;
    public final h5c q1;
    public final ImageView r1;
    public final ImageView s1;
    public final jl t1;
    public final jl u1;
    public final jl v1;
    public final jl w1;
    public jl x1;
    public int y1;

    public uma(Context context, h8c h8cVar, int i, jl jlVar, vh9 vh9Var) {
        super(1, h8cVar, context, true);
        this.a = i;
        this.R0 = true;
        this.y = true;
        ht htVar = pq7.v1(i).r4;
        long max = Math.max(htVar.q.f(), 10000000L);
        kl klVar = kl.b;
        this.v1 = jl.j(max, klVar);
        this.w1 = jl.j(htVar.r.f(), klVar);
        long f = htVar.o.f();
        kl klVar2 = kl.a;
        this.t1 = jl.h(f, klVar2);
        this.u1 = jl.h(htVar.p.f(), klVar2);
        H(l8c.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dg9.j(context, 0);
        linearLayout.addView(j, mgf.t(-1, 56, 55, 0, 0, 0, 0));
        kp kpVar = new kp(context, false, false, false);
        this.n1 = kpVar;
        int i2 = l8c.A6;
        n9c.U(kpVar, i2, null);
        kpVar.setTextSize(cn.M(20.0f));
        kpVar.setGravity(8388627);
        kpVar.setTypeface(cn.o());
        j.addView(kpVar, mgf.q(-1, -1, 1.0f, j38.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, mgf.l(1.0f, -1, -2));
        ab8 ab8Var = new ab8(context, null);
        this.k1 = ab8Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(cn.M(42.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        n9c.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        ab8Var.setLeftPadding(cn.M(28.0f));
        ab8Var.e(editTextBoldCursor);
        ab8Var.b(1.0f, jlVar != null && !jlVar.l() ? 1.0f : 0.0f, false);
        ab8Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new qv0(this, (byte) 18));
        ab8Var.addView(editTextBoldCursor, mgf.e(-1, -2, 48));
        linearLayout2.addView(ab8Var, mgf.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        ab8Var.addView(imageView, mgf.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        ab8Var.addView(imageView2, mgf.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        kp kpVar2 = new kp(context, false, false, false);
        this.p1 = kpVar2;
        int i3 = l8c.s6;
        n9c.U(kpVar2, i3, null);
        kpVar2.setTextSize(cn.M(13.0f));
        kpVar2.setGravity(5);
        ab8Var.addView(kpVar2, mgf.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        n9c.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, mgf.t(-1, -2, 55, 33, 4, 33, 0));
        h5c h5cVar = new h5c(context);
        this.q1 = h5cVar;
        h5cVar.c.setLayoutParams(mgf.d(20, 20.0f, (xo6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        h5cVar.b(xo6.M0(2131745686, null), xo6.M0(2131745687, null), true, false);
        h5cVar.setOnClickListener(new h29(this, (byte) 28));
        linearLayout2.addView(h5cVar, mgf.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, mgf.r(-1, -2, 80));
        f81 g = xyb.g(24, h8cVar, context, true);
        this.o1 = g;
        g.setOnClickListener(new s69(this, vh9Var, (byte) 13));
        g.i(xo6.M0(2131745710, null), false, true);
        linearLayout3.addView(g, mgf.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (jlVar != null) {
            A0(jl.j(jlVar.b, jlVar.a), !jlVar.l(), true, false);
        } else {
            A0(jl.j(0L, klVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new os6(this, (byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(jl jlVar, boolean z, boolean z2, boolean z3) {
        int i;
        kl klVar = kl.b;
        kl klVar2 = kl.a;
        jl jlVar2 = this.x1;
        int i2 = this.y1;
        this.y1 = 0;
        if (jlVar != null) {
            this.x1 = jlVar;
        } else {
            this.x1 = jl.j(0L, jlVar2.a);
            this.y1 |= 1;
        }
        long j = z0().b;
        jl jlVar3 = this.x1;
        if (j < jlVar3.b) {
            this.y1 |= 4;
        }
        if (!jlVar3.l()) {
            jl jlVar4 = this.x1;
            if ((jlVar4.a == klVar ? this.v1 : this.t1).b > jlVar4.b) {
                this.y1 |= 2;
            }
        }
        boolean z4 = z2 || jlVar2.a != this.x1.a;
        boolean z5 = z2 || jlVar2.b != this.x1.b;
        boolean z6 = z2 || i2 != this.y1;
        if (z6) {
            this.k1.a((this.y1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.s1;
            kp kpVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            kl klVar3 = this.x1.a;
            if (klVar3 == klVar2) {
                kpVar.c(xo6.M0(2131745681, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length())});
            } else if (klVar3 == klVar) {
                kpVar.c(xo6.M0(2131745680, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length() + 3)});
            }
            this.q1.c.a(this.x1.a == klVar, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                imageView2.animate().alpha(this.x1.a == klVar2 ? 1.0f : 0.0f).scaleX(this.x1.a == klVar2 ? 1.0f : 0.0f).scaleY(this.x1.a == klVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.x1.a == klVar ? 1.0f : 0.0f).scaleX(this.x1.a == klVar ? 1.0f : 0.0f).scaleY(this.x1.a == klVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.x1.a == klVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.x1.a == klVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            ab8 ab8Var = this.k1;
            int i3 = this.y1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = z0().g();
                ab8Var.setText(xo6.a0(null, null, 2131745683, objArr));
            } else {
                int i4 = i3 & 2;
                jl jlVar5 = this.x1;
                if (i4 != 0) {
                    jl jlVar6 = jlVar5.a == klVar ? this.v1 : this.t1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = jlVar6.g();
                    ab8Var.setText(xo6.a0(null, null, 2131745682, objArr2));
                } else {
                    ab8Var.setText(xo6.M0(jlVar5.a == klVar2 ? 2131745685 : 2131745684, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            f81 f81Var = this.o1;
            boolean z7 = (this.y1 != 0 || this.x1.b <= 0) ? i : 1;
            if (f81Var.h0 != z7) {
                f81Var.setEnabled(z7);
                f81Var.setClickable(z7);
                if (z3) {
                    j19.t(f81Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    f81Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            ht htVar = pq7.v1(this.a).r4;
            jl jlVar7 = this.x1;
            kl klVar4 = jlVar7.a;
            if (klVar4 == klVar2) {
                this.m1.setText(cn.W2(xo6.G((int) jl.j((jlVar7.b * htVar.m.f()) / 1000, jlVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (klVar4 == klVar) {
                this.m1.setText(cn.W2(xo6.a0(null, null, 2131745690, jl.j((jlVar7.b * htVar.n.f()) / 1000, jlVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            kl klVar5 = this.x1.a;
            int i5 = this.a;
            double d = klVar5 == klVar ? pq7.v1(i5).r4.k.i : pq7.v1(i5).r4.H3.i * 1.0E-5d;
            yk0.h();
            sb.append(yk0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
            this.p1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.x1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        cn.h3(new fka(this, (byte) 4), 50L);
    }

    public final jl z0() {
        return this.x1.a == kl.b ? this.w1 : this.u1;
    }
}
