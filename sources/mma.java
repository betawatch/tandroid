// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mma extends d01 {
    public final wa8 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final ip n1;
    public final z71 o1;
    public final ip p1;
    public final mod q1;
    public final ImageView r1;
    public final ImageView s1;
    public final hl t1;
    public final hl u1;
    public final hl v1;
    public final hl w1;
    public hl x1;
    public int y1;

    public mma(Context context, krd krdVar, int i, hl hlVar, pu9 pu9Var) {
        super(1, krdVar, context, true);
        this.a = i;
        this.R0 = true;
        this.y = true;
        ft ftVar = kq7.w1(i).r4;
        long max = Math.max(ftVar.q.f(), 10000000L);
        il ilVar = il.b;
        this.v1 = hl.j(max, ilVar);
        this.w1 = hl.j(ftVar.r.f(), ilVar);
        long f = ftVar.o.f();
        il ilVar2 = il.a;
        this.t1 = hl.h(f, ilVar2);
        this.u1 = hl.h(ftVar.p.f(), ilVar2);
        G(ord.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = de9.j(context, 0);
        linearLayout.addView(j, tzg.t(-1, 56, 55, 0, 0, 0, 0));
        ip ipVar = new ip(context, false, false, false);
        this.n1 = ipVar;
        int i2 = ord.A6;
        qsd.U(ipVar, i2, null);
        ipVar.setTextSize(an.M(20.0f));
        ipVar.setGravity(8388627);
        ipVar.setTypeface(an.o());
        j.addView(ipVar, tzg.q(-1, -1, 1.0f, e38.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, tzg.l(1.0f, -1, -2));
        wa8 wa8Var = new wa8(context, null);
        this.k1 = wa8Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(an.M(42.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        qsd.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        wa8Var.setLeftPadding(an.M(28.0f));
        wa8Var.e(editTextBoldCursor);
        wa8Var.b(1.0f, hlVar != null && !hlVar.l() ? 1.0f : 0.0f, false);
        wa8Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, (byte) 18));
        wa8Var.addView(editTextBoldCursor, tzg.e(-1, -2, 48));
        linearLayout2.addView(wa8Var, tzg.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        wa8Var.addView(imageView, tzg.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        wa8Var.addView(imageView2, tzg.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar2 = new ip(context, false, false, false);
        this.p1 = ipVar2;
        int i3 = ord.s6;
        qsd.U(ipVar2, i3, null);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setGravity(5);
        wa8Var.addView(ipVar2, tzg.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        qsd.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, tzg.t(-1, -2, 55, 33, 4, 33, 0));
        mod modVar = new mod(context);
        this.q1 = modVar;
        modVar.c.setLayoutParams(tzg.d(20, 20.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        modVar.b(qo6.M0(2131745689, null), qo6.M0(2131745690, null), true, false);
        modVar.setOnClickListener(new pz8(this, (byte) 29));
        linearLayout2.addView(modVar, tzg.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, tzg.r(-1, -2, 80));
        z71 g = ayb.g(24, krdVar, context, true);
        this.o1 = g;
        g.setOnClickListener(new n69(this, pu9Var, (byte) 13));
        g.i(qo6.M0(2131745713, null), false, true);
        linearLayout3.addView(g, tzg.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (hlVar != null) {
            A0(hl.j(hlVar.b, hlVar.a), !hlVar.l(), true, false);
        } else {
            A0(hl.j(0L, ilVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new is6(this, (byte) 17));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(hl hlVar, boolean z, boolean z2, boolean z3) {
        int i;
        il ilVar = il.b;
        il ilVar2 = il.a;
        hl hlVar2 = this.x1;
        int i2 = this.y1;
        this.y1 = 0;
        if (hlVar != null) {
            this.x1 = hlVar;
        } else {
            this.x1 = hl.j(0L, hlVar2.a);
            this.y1 |= 1;
        }
        long j = z0().b;
        hl hlVar3 = this.x1;
        if (j < hlVar3.b) {
            this.y1 |= 4;
        }
        if (!hlVar3.l()) {
            hl hlVar4 = this.x1;
            if ((hlVar4.a == ilVar ? this.v1 : this.t1).b > hlVar4.b) {
                this.y1 |= 2;
            }
        }
        boolean z4 = z2 || hlVar2.a != this.x1.a;
        boolean z5 = z2 || hlVar2.b != this.x1.b;
        boolean z6 = z2 || i2 != this.y1;
        if (z6) {
            this.k1.a((this.y1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.s1;
            ip ipVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            il ilVar3 = this.x1.a;
            if (ilVar3 == ilVar2) {
                ipVar.c(qo6.M0(2131745684, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length())});
            } else if (ilVar3 == ilVar) {
                ipVar.c(qo6.M0(2131745683, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length() + 3)});
            }
            this.q1.c.a(this.x1.a == ilVar, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                imageView2.animate().alpha(this.x1.a == ilVar2 ? 1.0f : 0.0f).scaleX(this.x1.a == ilVar2 ? 1.0f : 0.0f).scaleY(this.x1.a == ilVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.x1.a == ilVar ? 1.0f : 0.0f).scaleX(this.x1.a == ilVar ? 1.0f : 0.0f).scaleY(this.x1.a == ilVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.x1.a == ilVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.x1.a == ilVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            wa8 wa8Var = this.k1;
            int i3 = this.y1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = z0().g();
                wa8Var.setText(qo6.a0(null, null, 2131745686, objArr));
            } else {
                int i4 = i3 & 2;
                hl hlVar5 = this.x1;
                if (i4 != 0) {
                    hl hlVar6 = hlVar5.a == ilVar ? this.v1 : this.t1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = hlVar6.g();
                    wa8Var.setText(qo6.a0(null, null, 2131745685, objArr2));
                } else {
                    wa8Var.setText(qo6.M0(hlVar5.a == ilVar2 ? 2131745688 : 2131745687, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            z71 z71Var = this.o1;
            boolean z7 = (this.y1 != 0 || this.x1.b <= 0) ? i : 1;
            if (z71Var.h0 != z7) {
                z71Var.setEnabled(z7);
                z71Var.setClickable(z7);
                if (z3) {
                    g19.t(z71Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    z71Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            ft ftVar = kq7.w1(this.a).r4;
            hl hlVar7 = this.x1;
            il ilVar4 = hlVar7.a;
            if (ilVar4 == ilVar2) {
                this.m1.setText(an.X2(qo6.G((int) hl.j((hlVar7.b * ftVar.m.f()) / 1000, hlVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ilVar4 == ilVar) {
                this.m1.setText(an.X2(qo6.a0(null, null, 2131745693, hl.j((hlVar7.b * ftVar.n.f()) / 1000, hlVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            il ilVar5 = this.x1.a;
            int i5 = this.a;
            double d = ilVar5 == ilVar ? kq7.w1(i5).r4.k.i : kq7.w1(i5).r4.J3.i * 1.0E-5d;
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
            this.p1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.x1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        an.i3(new yja(this, (byte) 4), 50L);
    }

    public final hl z0() {
        return this.x1.a == il.b ? this.w1 : this.u1;
    }
}
