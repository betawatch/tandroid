// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u25 implements pb4, i45, lj0 {
    public final /* synthetic */ p35 a;

    public /* synthetic */ u25(p35 p35Var) {
        this.a = p35Var;
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        int i;
        p35 p35Var = this.a;
        ArrayList arrayList = p35Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            rx8 rx8Var = (rx8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    h25 h25Var = (h25) obj;
                    if (h25Var.h() != null && h25Var.h().equals(rx8Var.c)) {
                        h25Var.h = rx8Var;
                        if (h25Var.f() > j) {
                            j = h25Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((h25) obj2).g = j;
        }
        bm.f3(new kl4(p35Var, (byte) 20));
    }

    @Override // i45
    public final int h() {
        return cyb.u0(cyb.V5, this.a.H0);
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        bva bvaVar = this.a.r2;
        if (bvaVar != null) {
            bvaVar.setTitlesAlpha(f);
        }
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
