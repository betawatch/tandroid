// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class r81 extends q81 {
    public final ArrayList f;
    public final /* synthetic */ e91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r81(e91 e91Var, int i) {
        super(i);
        this.h = e91Var;
        this.f = new ArrayList();
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return !(this instanceof z81);
    }

    @Override // q81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        l81 l81Var = this.h.h;
        if (l81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? l81Var.d : b == 2 ? l81Var.e : b == 3 ? l81Var.f : b == 5 ? l81Var.g : b == 4 ? l81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    k81 k81Var = (k81) arrayList3.get(i);
                    x81 x81Var = new x81(2, true);
                    x81Var.d = k81Var;
                    arrayList2.add(x81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
