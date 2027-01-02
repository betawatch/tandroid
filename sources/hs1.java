// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hs1 extends k67 {
    public final /* synthetic */ ku1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(ku1 ku1Var, Context context, ku1 ku1Var2, bn0 bn0Var, r57 r57Var, w8d w8dVar, jlb jlbVar, int i, iu1 iu1Var, int i2, boolean z) {
        super(context, ku1Var2, bn0Var, r57Var, w8dVar, jlbVar, i, iu1Var, i2, z);
        this.L = ku1Var;
    }

    @Override // k67
    public final void b() {
        n57 n57Var;
        bu1 bu1Var;
        ku1 ku1Var = this.L;
        bu1 bu1Var2 = ku1Var.I5;
        if (bu1Var2 == null || (n57Var = bu1Var2.a) == null || !((bu1Var = ku1Var.C5.d) == null || bu1Var.a == null || n57Var.j1() == ku1Var.C5.d.a.j1())) {
            ku1Var.I5 = ku1Var.C5.d;
        }
    }

    @Override // k67
    public final void c(boolean z) {
        int i;
        boolean z2;
        p57 p57Var;
        a(false);
        ku1 ku1Var = this.L;
        r57 r57Var = ku1Var.C5;
        if (r57Var != null) {
            if (!z) {
                ku1Var.J5 = true;
            }
            p57 p57Var2 = r57Var.b;
            if (p57Var2 != null) {
                int size = p57Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    n57 n57Var = (n57) ku1Var.C5.b.e.get(i2);
                    if (n57Var.Q4()) {
                        i = 3;
                    } else if (n57Var.g4()) {
                        if (i != 2) {
                            i = n57Var.m4() ? 2 : 1;
                        }
                    } else if (n57Var.N3()) {
                        z2 = true;
                    }
                    ku1Var.t6[0].put(n57Var.j1(), n57Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle l = vd4.l(3, "onlySelect", "dialogsType", true);
            l.putBoolean("quote", !z);
            boolean z3 = (z || (p57Var = ku1Var.C5.a) == null || p57Var.e.isEmpty() || ku1Var.C5.d != null) ? false : true;
            l.putBoolean("reply_to", z3);
            if (z3) {
                ku1Var.hb(l, (n57) ku1Var.C5.a.e.get(0));
            }
            l.putInt("hasPoll", i);
            l.putBoolean("hasInvoice", z2);
            p57 p57Var3 = ku1Var.C5.b;
            l.putInt("messagesCount", p57Var3 != null ? p57Var3.e.size() : 0);
            l.putBoolean("canSelectTopics", true);
            dk3 dk3Var = new dk3(l);
            dk3Var.H2 = ku1Var;
            ku1Var.presentFragment(dk3Var);
        }
    }
}
