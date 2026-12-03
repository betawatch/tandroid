// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m05 implements ta4, c25, aj0 {
    public final /* synthetic */ i15 a;

    public /* synthetic */ m05(i15 i15Var) {
        this.a = i15Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        bra braVar = this.a.q2;
        if (braVar != null) {
            braVar.setTitlesAlpha(f);
        }
    }

    @Override // aj0
    public final void f(fj0 fj0Var, List list) {
        int i;
        i15 i15Var = this.a;
        ArrayList arrayList = i15Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            gu8 gu8Var = (gu8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zz4 zz4Var = (zz4) obj;
                    if (zz4Var.h() != null && zz4Var.h().equals(gu8Var.c)) {
                        zz4Var.h = gu8Var;
                        if (zz4Var.f() > j) {
                            j = zz4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((zz4) obj2).g = j;
        }
        pl.e3(new vl4(i15Var, (byte) 18));
    }

    @Override // c25
    public final int g() {
        return wtb.v0(wtb.b6, this.a.H0);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
