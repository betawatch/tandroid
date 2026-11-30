// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class k71 extends j71 {
    public final ArrayList f;
    public final /* synthetic */ x71 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k71(x71 x71Var, int i) {
        super(i);
        this.h = x71Var;
        this.f = new ArrayList();
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return !(this instanceof s71);
    }

    @Override // j71
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        e71 e71Var = this.h.h;
        if (e71Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? e71Var.d : b == 2 ? e71Var.e : b == 3 ? e71Var.f : b == 5 ? e71Var.g : b == 4 ? e71Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    d71 d71Var = (d71) arrayList3.get(i);
                    q71 q71Var = new q71(2, true);
                    q71Var.d = d71Var;
                    arrayList2.add(q71Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
