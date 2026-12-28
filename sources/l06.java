// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l06 extends FrameLayout implements tie {
    public final cg0 a;
    public final hua b;
    public final hua c;
    public final sd0 d;
    public final ji2 e;
    public ex2 f;
    public CharSequence h;
    public int n;

    public l06(Context context, boolean z) {
        super(context);
        this.d = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, nqh.d(46, 46.0f, (ki6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ki6.a0;
        addView(linearLayout, nqh.d(-1, -1.0f, yv7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, nqh.l(1.0f, 0, 58));
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.A6, null);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(15);
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        frameLayout.addView(huaVar, nqh.d(-1, 20.0f, (ki6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(13);
        huaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
        frameLayout.addView(huaVar2, nqh.d(-1, 20.0f, (ki6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            ji2 ji2Var = new ji2(21, null, context);
            this.e = ji2Var;
            ji2Var.b(-1, aje.X5, aje.e7);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ki6.a0;
            addView(ji2Var, nqh.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        l49 l49Var = new l49(context);
        l49Var.setText(ki6.M0(2131748816, null));
        l49Var.setTextSize(1, 14.0f);
        cke.X(l49Var, aje.Bi, null);
        l49Var.setProgressColor(aje.v0(null, aje.wi, false));
        int i = aje.Ql;
        wu9 e = sie.e(aje.v0(null, i, false), 16.0f);
        yje M = cke.M(i);
        yje e2 = cke.e(i);
        l49Var.setBackground(e);
        cke.j(l49Var, e, M, e2, null);
        l49Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        linearLayout.addView(l49Var, nqh.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        l49Var.setOnClickListener(new s35(this, (byte) 17));
    }

    public final void a(ex2 ex2Var, CharSequence charSequence) {
        this.f = ex2Var;
        this.h = charSequence;
        if (ex2Var == null) {
            return;
        }
        long j = ex2Var.a;
        String str = ex2Var.i;
        String str2 = ex2Var.j;
        sd0 sd0Var = this.d;
        sd0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        hua huaVar = this.b;
        if (charSequence2 != null) {
            huaVar.l(charSequence2, true);
        } else {
            ex2 ex2Var2 = this.f;
            huaVar.l(hx2.m(0, ex2Var2.i, ex2Var2.j), false);
        }
        int i = aje.s6;
        Integer valueOf = Integer.valueOf(i);
        hua huaVar2 = this.c;
        huaVar2.setTag(valueOf);
        cke.W(huaVar2, i, null);
        ex2 ex2Var3 = this.f;
        int i2 = ex2Var3.l;
        if (i2 > 0) {
            huaVar2.l(ki6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            huaVar2.l((CharSequence) ex2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(sd0Var);
    }

    public ex2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // tie
    public final void updateColors() {
        try {
            int v0 = (((((((((((((aje.v0(null, aje.D7, false) * 31) + aje.v0(null, aje.I7, false)) * 31) + aje.v0(null, aje.J7, false)) * 31) + aje.v0(null, aje.K7, false)) * 31) + aje.v0(null, aje.L7, false)) * 31) + aje.v0(null, aje.M7, false)) * 31) + aje.v0(null, aje.N7, false)) * 31) + aje.v0(null, aje.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                cg0 cg0Var = this.a;
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
