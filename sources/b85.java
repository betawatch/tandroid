// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b85 implements zf4, aa5, uk0 {
    public final /* synthetic */ w85 a;

    public /* synthetic */ b85(w85 w85Var) {
        this.a = w85Var;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        o3b o3bVar = this.a.u2;
        if (o3bVar != null) {
            o3bVar.setTitlesAlpha(f);
        }
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
        int i;
        w85 w85Var = this.a;
        ArrayList arrayList = w85Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            x49 x49Var = (x49) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    o75 o75Var = (o75) obj;
                    if (o75Var.h() != null && o75Var.h().equals(x49Var.c)) {
                        o75Var.h = x49Var;
                        if (o75Var.f() > j) {
                            j = o75Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((o75) obj2).g = j;
        }
        an.h3(new ap4(w85Var, (byte) 26));
    }

    @Override // aa5
    public final int h() {
        return fqd.u0(fqd.V5, this.a.K0);
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
