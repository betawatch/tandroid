// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class h81 extends g81 {
    public final ArrayList f;
    public final /* synthetic */ u81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h81(u81 u81Var, int i) {
        super(i);
        this.h = u81Var;
        this.f = new ArrayList();
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return !(this instanceof p81);
    }

    @Override // g81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        b81 b81Var = this.h.h;
        if (b81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? b81Var.d : b == 2 ? b81Var.e : b == 3 ? b81Var.f : b == 5 ? b81Var.g : b == 4 ? b81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    a81 a81Var = (a81) arrayList3.get(i);
                    n81 n81Var = new n81(2, true);
                    n81Var.d = a81Var;
                    arrayList2.add(n81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
