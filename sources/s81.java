// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class s81 extends r81 {
    public final ArrayList f;
    public final /* synthetic */ g91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s81(g91 g91Var, int i) {
        super(i);
        this.h = g91Var;
        this.f = new ArrayList();
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return !(this instanceof b91);
    }

    @Override // r81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        m81 m81Var = this.h.h;
        if (m81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? m81Var.d : b == 2 ? m81Var.e : b == 3 ? m81Var.f : b == 5 ? m81Var.g : b == 4 ? m81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    l81 l81Var = (l81) arrayList3.get(i);
                    z81 z81Var = new z81(2, true);
                    z81Var.d = l81Var;
                    arrayList2.add(z81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
