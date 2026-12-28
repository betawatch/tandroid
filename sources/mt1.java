// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mt1 extends wb7 {
    public final /* synthetic */ yv1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(yv1 yv1Var, Context context, yv1 yv1Var2, kn0 kn0Var, bb7 bb7Var, qzc qzcVar, tub tubVar, int i, sb7 sb7Var, int i2, boolean z) {
        super(context, yv1Var2, kn0Var, bb7Var, qzcVar, tubVar, i, sb7Var, i2, z);
        this.L = yv1Var;
    }

    @Override // wb7
    public final void b() {
        xa7 xa7Var;
        pv1 pv1Var;
        yv1 yv1Var = this.L;
        pv1 pv1Var2 = yv1Var.I5;
        if (pv1Var2 == null || (xa7Var = pv1Var2.a) == null || !((pv1Var = yv1Var.C5.d) == null || pv1Var.a == null || xa7Var.j1() == yv1Var.C5.d.a.j1())) {
            yv1Var.I5 = yv1Var.C5.d;
        }
    }

    @Override // wb7
    public final void c(boolean z) {
        int i;
        boolean z2;
        za7 za7Var;
        a(false);
        yv1 yv1Var = this.L;
        bb7 bb7Var = yv1Var.C5;
        if (bb7Var != null) {
            if (!z) {
                yv1Var.J5 = true;
            }
            za7 za7Var2 = bb7Var.b;
            if (za7Var2 != null) {
                int size = za7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    xa7 xa7Var = (xa7) yv1Var.C5.b.e.get(i2);
                    if (xa7Var.P4()) {
                        i = 3;
                    } else if (xa7Var.f4()) {
                        if (i != 2) {
                            i = xa7Var.l4() ? 2 : 1;
                        }
                    } else if (xa7Var.M3()) {
                        z2 = true;
                    }
                    yv1Var.t6[0].put(xa7Var.j1(), xa7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle k = rh4.k(3, "onlySelect", "dialogsType", true);
            k.putBoolean("quote", !z);
            boolean z3 = (z || (za7Var = yv1Var.C5.a) == null || za7Var.e.isEmpty() || yv1Var.C5.d != null) ? false : true;
            k.putBoolean("reply_to", z3);
            if (z3) {
                yv1Var.hb(k, (xa7) yv1Var.C5.a.e.get(0));
            }
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            za7 za7Var3 = yv1Var.C5.b;
            k.putInt("messagesCount", za7Var3 != null ? za7Var3.e.size() : 0);
            k.putBoolean("canSelectTopics", true);
            zm3 zm3Var = new zm3(k);
            zm3Var.H2 = yv1Var;
            yv1Var.presentFragment(zm3Var);
        }
    }
}
