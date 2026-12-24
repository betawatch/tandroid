// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f35 implements nb4, u45, lj0 {
    public final /* synthetic */ a45 a;

    public /* synthetic */ f35(a45 a45Var) {
        this.a = a45Var;
    }

    @Override // lj0
    public final void b(pj0 pj0Var, List list) {
        int i;
        a45 a45Var = this.a;
        ArrayList arrayList = a45Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            jz8 jz8Var = (jz8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    t25 t25Var = (t25) obj;
                    if (t25Var.h() != null && t25Var.h().equals(jz8Var.c)) {
                        t25Var.h = jz8Var;
                        if (t25Var.f() > j) {
                            j = t25Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((t25) obj2).g = j;
        }
        bm.g3(new mn4(a45Var, (byte) 20));
    }

    @Override // u45
    public final int i() {
        return p0c.u0(p0c.V5, this.a.H0);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        dxa dxaVar = this.a.r2;
        if (dxaVar != null) {
            dxaVar.setTitlesAlpha(f);
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
