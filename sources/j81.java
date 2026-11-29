// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class j81 extends i81 {
    public final ArrayList f;
    public final /* synthetic */ x81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j81(x81 x81Var, int i) {
        super(i);
        this.h = x81Var;
        this.f = new ArrayList();
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return !(this instanceof s81);
    }

    @Override // i81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        d81 d81Var = this.h.h;
        if (d81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? d81Var.d : b == 2 ? d81Var.e : b == 3 ? d81Var.f : b == 5 ? d81Var.g : b == 4 ? d81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    c81 c81Var = (c81) arrayList3.get(i);
                    q81 q81Var = new q81(2, true);
                    q81Var.d = c81Var;
                    arrayList2.add(q81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
