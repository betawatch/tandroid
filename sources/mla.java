// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mla extends d01 {
    public final y98 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final ip n1;
    public final y71 o1;
    public final ip p1;
    public final dnd q1;
    public final ImageView r1;
    public final ImageView s1;
    public final hl t1;
    public final hl u1;
    public final hl v1;
    public final hl w1;
    public hl x1;
    public int y1;

    public mla(Context context, bqd bqdVar, int i, hl hlVar, qt9 qt9Var) {
        super(1, bqdVar, context, true);
        this.a = i;
        this.R0 = true;
        this.y = true;
        ft ftVar = wp7.w1(i).r4;
        long max = Math.max(ftVar.q.f(), 10000000L);
        il ilVar = il.b;
        this.v1 = hl.j(max, ilVar);
        this.w1 = hl.j(ftVar.r.f(), ilVar);
        long f = ftVar.o.f();
        il ilVar2 = il.a;
        this.t1 = hl.h(f, ilVar2);
        this.u1 = hl.h(ftVar.p.f(), ilVar2);
        G(fqd.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dd9.j(context, 0);
        linearLayout.addView(j, hyg.t(-1, 56, 55, 0, 0, 0, 0));
        ip ipVar = new ip(context, false, false, false);
        this.n1 = ipVar;
        int i2 = fqd.A6;
        hrd.U(ipVar, i2, null);
        ipVar.setTextSize(an.M(20.0f));
        ipVar.setGravity(8388627);
        ipVar.setTypeface(an.o());
        j.addView(ipVar, hyg.q(-1, -1, 1.0f, q28.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, hyg.l(1.0f, -1, -2));
        y98 y98Var = new y98(context, null);
        this.k1 = y98Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(an.M(42.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        hrd.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        y98Var.setLeftPadding(an.M(28.0f));
        y98Var.e(editTextBoldCursor);
        y98Var.b(1.0f, hlVar != null && !hlVar.l() ? 1.0f : 0.0f, false);
        y98Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, (byte) 18));
        y98Var.addView(editTextBoldCursor, hyg.e(-1, -2, 48));
        linearLayout2.addView(y98Var, hyg.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        y98Var.addView(imageView, hyg.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        y98Var.addView(imageView2, hyg.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar2 = new ip(context, false, false, false);
        this.p1 = ipVar2;
        int i3 = fqd.s6;
        hrd.U(ipVar2, i3, null);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setGravity(5);
        y98Var.addView(ipVar2, hyg.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        hrd.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, hyg.t(-1, -2, 55, 33, 4, 33, 0));
        dnd dndVar = new dnd(context);
        this.q1 = dndVar;
        dndVar.c.setLayoutParams(hyg.d(20, 20.0f, (oo6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        dndVar.b(oo6.M0(2131745689, null), oo6.M0(2131745690, null), true, false);
        dndVar.setOnClickListener(new py8(this, (byte) 29));
        linearLayout2.addView(dndVar, hyg.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, hyg.r(-1, -2, 80));
        y71 g = uwb.g(24, bqdVar, context, true);
        this.o1 = g;
        g.setOnClickListener(new o59(this, qt9Var, (byte) 13));
        g.i(oo6.M0(2131745713, null), false, true);
        linearLayout3.addView(g, hyg.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (hlVar != null) {
            A0(hl.j(hlVar.b, hlVar.a), !hlVar.l(), true, false);
        } else {
            A0(hl.j(0L, ilVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new gs6(this, (byte) 17));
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
                ipVar.c(oo6.M0(2131745684, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length())});
            } else if (ilVar3 == ilVar) {
                ipVar.c(oo6.M0(2131745683, null), z3, true);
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
            y98 y98Var = this.k1;
            int i3 = this.y1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = z0().g();
                y98Var.setText(oo6.a0(null, null, 2131745686, objArr));
            } else {
                int i4 = i3 & 2;
                hl hlVar5 = this.x1;
                if (i4 != 0) {
                    hl hlVar6 = hlVar5.a == ilVar ? this.v1 : this.t1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = hlVar6.g();
                    y98Var.setText(oo6.a0(null, null, 2131745685, objArr2));
                } else {
                    y98Var.setText(oo6.M0(hlVar5.a == ilVar2 ? 2131745688 : 2131745687, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            y71 y71Var = this.o1;
            boolean z7 = (this.y1 != 0 || this.x1.b <= 0) ? i : 1;
            if (y71Var.h0 != z7) {
                y71Var.setEnabled(z7);
                y71Var.setClickable(z7);
                if (z3) {
                    g09.t(y71Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    y71Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            ft ftVar = wp7.w1(this.a).r4;
            hl hlVar7 = this.x1;
            il ilVar4 = hlVar7.a;
            if (ilVar4 == ilVar2) {
                this.m1.setText(an.X2(oo6.G((int) hl.j((hlVar7.b * ftVar.m.f()) / 1000, hlVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ilVar4 == ilVar) {
                this.m1.setText(an.X2(oo6.a0(null, null, 2131745693, hl.j((hlVar7.b * ftVar.n.f()) / 1000, hlVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            il ilVar5 = this.x1.a;
            int i5 = this.a;
            double d = ilVar5 == ilVar ? wp7.w1(i5).r4.k.i : wp7.w1(i5).r4.I3.i * 1.0E-5d;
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
        an.i3(new xia(this, (byte) 4), 50L);
    }

    public final hl z0() {
        return this.x1.a == il.b ? this.w1 : this.u1;
    }
}
