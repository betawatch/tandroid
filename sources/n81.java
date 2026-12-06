// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class n81 extends m81 {
    public final ArrayList f;
    public final /* synthetic */ a91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n81(a91 a91Var, int i) {
        super(i);
        this.h = a91Var;
        this.f = new ArrayList();
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return !(this instanceof v81);
    }

    @Override // m81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        h81 h81Var = this.h.h;
        if (h81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? h81Var.d : b == 2 ? h81Var.e : b == 3 ? h81Var.f : b == 5 ? h81Var.g : b == 4 ? h81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    g81 g81Var = (g81) arrayList3.get(i);
                    t81 t81Var = new t81(2, true);
                    t81Var.d = g81Var;
                    arrayList2.add(t81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
