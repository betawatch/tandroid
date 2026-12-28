// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kca extends dz0 {
    public final f38 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final vo n1;
    public final v61 o1;
    public final vo p1;
    public final yfe q1;
    public final ImageView r1;
    public final ImageView s1;
    public final uk t1;
    public final uk u1;
    public final uk v1;
    public final uk w1;
    public uk x1;
    public int y1;

    public kca(Context context, wie wieVar, int i, uk ukVar, jl9 jl9Var) {
        super(1, wieVar, context, true);
        this.a = i;
        this.R0 = true;
        this.y = true;
        ss ssVar = gj7.w1(i).r4;
        long max = Math.max(ssVar.q.f(), 10000000L);
        vk vkVar = vk.b;
        this.v1 = uk.j(max, vkVar);
        this.w1 = uk.j(ssVar.r.f(), vkVar);
        long f = ssVar.o.f();
        vk vkVar2 = vk.a;
        this.t1 = uk.h(f, vkVar2);
        this.u1 = uk.h(ssVar.p.f(), vkVar2);
        F(aje.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = g59.j(context, 0);
        linearLayout.addView(j, nqh.t(-1, 56, 55, 0, 0, 0, 0));
        vo voVar = new vo(context, false, false, false);
        this.n1 = voVar;
        int i2 = aje.A6;
        cke.U(voVar, i2, null);
        voVar.setTextSize(nm.M(20.0f));
        voVar.setGravity(8388627);
        voVar.setTypeface(nm.o());
        j.addView(voVar, nqh.q(-1, -1, 1.0f, yv7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, nqh.l(1.0f, -1, -2));
        f38 f38Var = new f38(context, null);
        this.k1 = f38Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(nm.M(42.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        cke.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        f38Var.setLeftPadding(nm.M(28.0f));
        f38Var.e(editTextBoldCursor);
        f38Var.b(1.0f, ukVar != null && !ukVar.l() ? 1.0f : 0.0f, false);
        f38Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 18));
        f38Var.addView(editTextBoldCursor, nqh.e(-1, -2, 48));
        linearLayout2.addView(f38Var, nqh.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        f38Var.addView(imageView, nqh.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        f38Var.addView(imageView2, nqh.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        vo voVar2 = new vo(context, false, false, false);
        this.p1 = voVar2;
        int i3 = aje.s6;
        cke.U(voVar2, i3, null);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setGravity(5);
        f38Var.addView(voVar2, nqh.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        cke.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, nqh.t(-1, -2, 55, 33, 4, 33, 0));
        yfe yfeVar = new yfe(context);
        this.q1 = yfeVar;
        yfeVar.c.setLayoutParams(nqh.d(20, 20.0f, (ki6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        yfeVar.b(ki6.M0(2131745689, null), ki6.M0(2131745690, null), true, false);
        yfeVar.setOnClickListener(new fr8(this, (byte) 29));
        linearLayout2.addView(yfeVar, nqh.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, nqh.r(-1, -2, 80));
        v61 h = emb.h(24, wieVar, context, true);
        this.o1 = h;
        h.setOnClickListener(new zx8(this, jl9Var, (byte) 13));
        h.i(ki6.M0(2131745713, null), false, true);
        linearLayout3.addView(h, nqh.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (ukVar != null) {
            A0(uk.j(ukVar.b, ukVar.a), !ukVar.l(), true, false);
        } else {
            A0(uk.j(0L, vkVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new h25(this, (byte) 22));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(uk ukVar, boolean z, boolean z2, boolean z3) {
        int i;
        vk vkVar = vk.b;
        vk vkVar2 = vk.a;
        uk ukVar2 = this.x1;
        int i2 = this.y1;
        this.y1 = 0;
        if (ukVar != null) {
            this.x1 = ukVar;
        } else {
            this.x1 = uk.j(0L, ukVar2.a);
            this.y1 |= 1;
        }
        long j = z0().b;
        uk ukVar3 = this.x1;
        if (j < ukVar3.b) {
            this.y1 |= 4;
        }
        if (!ukVar3.l()) {
            uk ukVar4 = this.x1;
            if ((ukVar4.a == vkVar ? this.v1 : this.t1).b > ukVar4.b) {
                this.y1 |= 2;
            }
        }
        boolean z4 = z2 || ukVar2.a != this.x1.a;
        boolean z5 = z2 || ukVar2.b != this.x1.b;
        boolean z6 = z2 || i2 != this.y1;
        if (z6) {
            this.k1.a((this.y1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.s1;
            vo voVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            vk vkVar3 = this.x1.a;
            if (vkVar3 == vkVar2) {
                voVar.c(ki6.M0(2131745684, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length())});
            } else if (vkVar3 == vkVar) {
                voVar.c(ki6.M0(2131745683, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length() + 3)});
            }
            this.q1.c.a(this.x1.a == vkVar, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                imageView2.animate().alpha(this.x1.a == vkVar2 ? 1.0f : 0.0f).scaleX(this.x1.a == vkVar2 ? 1.0f : 0.0f).scaleY(this.x1.a == vkVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.x1.a == vkVar ? 1.0f : 0.0f).scaleX(this.x1.a == vkVar ? 1.0f : 0.0f).scaleY(this.x1.a == vkVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.x1.a == vkVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.x1.a == vkVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            f38 f38Var = this.k1;
            int i3 = this.y1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = z0().g();
                f38Var.setText(ki6.a0(null, null, 2131745686, objArr));
            } else {
                int i4 = i3 & 2;
                uk ukVar5 = this.x1;
                if (i4 != 0) {
                    uk ukVar6 = ukVar5.a == vkVar ? this.v1 : this.t1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = ukVar6.g();
                    f38Var.setText(ki6.a0(null, null, 2131745685, objArr2));
                } else {
                    f38Var.setText(ki6.M0(ukVar5.a == vkVar2 ? 2131745688 : 2131745687, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            v61 v61Var = this.o1;
            boolean z7 = (this.y1 != 0 || this.x1.b <= 0) ? i : 1;
            if (v61Var.h0 != z7) {
                v61Var.setEnabled(z7);
                v61Var.setClickable(z7);
                if (z3) {
                    vs8.t(v61Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    v61Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            ss ssVar = gj7.w1(this.a).r4;
            uk ukVar7 = this.x1;
            vk vkVar4 = ukVar7.a;
            if (vkVar4 == vkVar2) {
                this.m1.setText(nm.X2(ki6.G((int) uk.j((ukVar7.b * ssVar.m.f()) / 1000, ukVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (vkVar4 == vkVar) {
                this.m1.setText(nm.X2(ki6.a0(null, null, 2131745693, uk.j((ukVar7.b * ssVar.n.f()) / 1000, ukVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk vkVar5 = this.x1.a;
            int i5 = this.a;
            double d = vkVar5 == vkVar ? gj7.w1(i5).r4.k.i : gj7.w1(i5).r4.I3.i * 1.0E-5d;
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
            this.p1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.x1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        nm.i3(new i7a(this, (byte) 7), 50L);
    }

    public final uk z0() {
        return this.x1.a == vk.b ? this.w1 : this.u1;
    }
}
