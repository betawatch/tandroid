// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class na1 extends ma1 {
    public final ArrayList f;
    public final /* synthetic */ ab1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na1(ab1 ab1Var, int i) {
        super(i);
        this.h = ab1Var;
        this.f = new ArrayList();
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return !(this instanceof va1);
    }

    @Override // ma1
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ha1 ha1Var = this.h.h;
        if (ha1Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? ha1Var.d : b == 2 ? ha1Var.e : b == 3 ? ha1Var.f : b == 5 ? ha1Var.g : b == 4 ? ha1Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ga1 ga1Var = (ga1) arrayList3.get(i);
                    ta1 ta1Var = new ta1(2, true);
                    ta1Var.d = ga1Var;
                    arrayList2.add(ta1Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
