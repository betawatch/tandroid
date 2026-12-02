// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz4 implements y94, g15, mi0 {
    public final /* synthetic */ m05 a;

    public /* synthetic */ qz4(m05 m05Var) {
        this.a = m05Var;
    }

    @Override // mi0
    public final void f(ri0 ri0Var, List list) {
        int i;
        m05 m05Var = this.a;
        ArrayList arrayList = m05Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            pt8 pt8Var = (pt8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dz4 dz4Var = (dz4) obj;
                    if (dz4Var.h() != null && dz4Var.h().equals(pt8Var.c)) {
                        dz4Var.h = pt8Var;
                        if (dz4Var.f() > j) {
                            j = dz4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((dz4) obj2).g = j;
        }
        gl.d3(new lj4(m05Var, (byte) 19));
    }

    @Override // g15
    public final int g() {
        return etb.v0(etb.b6, this.a.H0);
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        lqa lqaVar = this.a.q2;
        if (lqaVar != null) {
            lqaVar.setTitlesAlpha(f);
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
