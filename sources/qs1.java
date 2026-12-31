// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qs1 extends y87 {
    public final /* synthetic */ wu1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(wu1 wu1Var, Context context, wu1 wu1Var2, en0 en0Var, d87 d87Var, s8d s8dVar, iqb iqbVar, int i, u87 u87Var, int i2, boolean z) {
        super(context, wu1Var2, en0Var, d87Var, s8dVar, iqbVar, i, u87Var, i2, z);
        this.L = wu1Var;
    }

    @Override // y87
    public final void b() {
        z77 z77Var;
        nu1 nu1Var;
        wu1 wu1Var = this.L;
        nu1 nu1Var2 = wu1Var.I5;
        if (nu1Var2 == null || (z77Var = nu1Var2.a) == null || !((nu1Var = wu1Var.C5.d) == null || nu1Var.a == null || z77Var.j1() == wu1Var.C5.d.a.j1())) {
            wu1Var.I5 = wu1Var.C5.d;
        }
    }

    @Override // y87
    public final void c(boolean z) {
        int i;
        boolean z2;
        b87 b87Var;
        a(false);
        wu1 wu1Var = this.L;
        d87 d87Var = wu1Var.C5;
        if (d87Var != null) {
            if (!z) {
                wu1Var.J5 = true;
            }
            b87 b87Var2 = d87Var.b;
            if (b87Var2 != null) {
                int size = b87Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    z77 z77Var = (z77) wu1Var.C5.b.e.get(i2);
                    if (z77Var.Q4()) {
                        i = 3;
                    } else if (z77Var.g4()) {
                        if (i != 2) {
                            i = z77Var.m4() ? 2 : 1;
                        }
                    } else if (z77Var.N3()) {
                        z2 = true;
                    }
                    wu1Var.t6[0].put(z77Var.j1(), z77Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
            l.putBoolean("quote", !z);
            boolean z3 = (z || (b87Var = wu1Var.C5.a) == null || b87Var.e.isEmpty() || wu1Var.C5.d != null) ? false : true;
            l.putBoolean("reply_to", z3);
            if (z3) {
                wu1Var.hb(l, (z77) wu1Var.C5.a.e.get(0));
            }
            l.putInt("hasPoll", i);
            l.putBoolean("hasInvoice", z2);
            b87 b87Var3 = wu1Var.C5.b;
            l.putInt("messagesCount", b87Var3 != null ? b87Var3.e.size() : 0);
            l.putBoolean("canSelectTopics", true);
            jl3 jl3Var = new jl3(l);
            jl3Var.H2 = wu1Var;
            wu1Var.presentFragment(jl3Var);
        }
    }
}
