// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class m91 extends l91 {
    public final ArrayList f;
    public final /* synthetic */ aa1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(aa1 aa1Var, int i) {
        super(i);
        this.h = aa1Var;
        this.f = new ArrayList();
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return !(this instanceof v91);
    }

    @Override // l91
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        g91 g91Var = this.h.h;
        if (g91Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? g91Var.d : b == 2 ? g91Var.e : b == 3 ? g91Var.f : b == 5 ? g91Var.g : b == 4 ? g91Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    f91 f91Var = (f91) arrayList3.get(i);
                    t91 t91Var = new t91(2, true);
                    t91Var.d = f91Var;
                    arrayList2.add(t91Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
