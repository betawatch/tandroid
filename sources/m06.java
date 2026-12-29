// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m06 extends FrameLayout implements rle {
    public final cg0 a;
    public final bwa b;
    public final bwa c;
    public final sd0 d;
    public final ki2 e;
    public gx2 f;
    public CharSequence h;
    public int n;

    public m06(Context context, boolean z) {
        super(context);
        this.d = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, euh.d(46, 46.0f, (fj6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = fj6.a0;
        addView(linearLayout, euh.d(-1, -1.0f, ex7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, euh.l(1.0f, 0, 58));
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(15);
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
        frameLayout.addView(bwaVar, euh.d(-1, 20.0f, (fj6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.c = bwaVar2;
        bwaVar2.setTextSize(13);
        bwaVar2.setGravity((fj6.a0 ? 5 : 3) | 48);
        frameLayout.addView(bwaVar2, euh.d(-1, 20.0f, (fj6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            ki2 ki2Var = new ki2(21, null, context);
            this.e = ki2Var;
            ki2Var.b(-1, yle.X5, yle.e7);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fj6.a0;
            addView(ki2Var, euh.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        d69 d69Var = new d69(context);
        d69Var.setText(fj6.M0(2131748816, null));
        d69Var.setTextSize(1, 14.0f);
        ane.X(d69Var, yle.Bi, null);
        d69Var.setProgressColor(yle.v0(null, yle.wi, false));
        int i = yle.Ql;
        qw9 e = qle.e(yle.v0(null, i, false), 16.0f);
        wme M = ane.M(i);
        wme e2 = ane.e(i);
        d69Var.setBackground(e);
        ane.j(d69Var, e, M, e2, null);
        d69Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        linearLayout.addView(d69Var, euh.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        d69Var.setOnClickListener(new t35(this, (byte) 17));
    }

    public final void a(gx2 gx2Var, CharSequence charSequence) {
        this.f = gx2Var;
        this.h = charSequence;
        if (gx2Var == null) {
            return;
        }
        long j = gx2Var.a;
        String str = gx2Var.i;
        String str2 = gx2Var.j;
        sd0 sd0Var = this.d;
        sd0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        bwa bwaVar = this.b;
        if (charSequence2 != null) {
            bwaVar.l(charSequence2, true);
        } else {
            gx2 gx2Var2 = this.f;
            bwaVar.l(jx2.m(0, gx2Var2.i, gx2Var2.j), false);
        }
        int i = yle.s6;
        Integer valueOf = Integer.valueOf(i);
        bwa bwaVar2 = this.c;
        bwaVar2.setTag(valueOf);
        ane.W(bwaVar2, i, null);
        gx2 gx2Var3 = this.f;
        int i2 = gx2Var3.l;
        if (i2 > 0) {
            bwaVar2.l(fj6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            bwaVar2.l((CharSequence) gx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(sd0Var);
    }

    public gx2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // rle
    public final void updateColors() {
        try {
            int v0 = (((((((((((((yle.v0(null, yle.D7, false) * 31) + yle.v0(null, yle.I7, false)) * 31) + yle.v0(null, yle.J7, false)) * 31) + yle.v0(null, yle.K7, false)) * 31) + yle.v0(null, yle.L7, false)) * 31) + yle.v0(null, yle.M7, false)) * 31) + yle.v0(null, yle.N7, false)) * 31) + yle.v0(null, yle.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                cg0 cg0Var = this.a;
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
