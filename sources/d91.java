// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class d91 extends c91 {
    public final ArrayList f;
    public final /* synthetic */ q91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(q91 q91Var, int i) {
        super(i);
        this.h = q91Var;
        this.f = new ArrayList();
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return !(this instanceof l91);
    }

    @Override // c91
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        x81 x81Var = this.h.h;
        if (x81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? x81Var.d : b == 2 ? x81Var.e : b == 3 ? x81Var.f : b == 5 ? x81Var.g : b == 4 ? x81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    w81 w81Var = (w81) arrayList3.get(i);
                    j91 j91Var = new j91(2, true);
                    j91Var.d = w81Var;
                    arrayList2.add(j91Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
