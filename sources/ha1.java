// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ha1 extends ga1 {
    public final ArrayList f;
    public final /* synthetic */ ua1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha1(ua1 ua1Var, int i) {
        super(i);
        this.h = ua1Var;
        this.f = new ArrayList();
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return !(this instanceof pa1);
    }

    @Override // ga1
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ba1 ba1Var = this.h.h;
        if (ba1Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? ba1Var.d : b == 2 ? ba1Var.e : b == 3 ? ba1Var.f : b == 5 ? ba1Var.g : b == 4 ? ba1Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    aa1 aa1Var = (aa1) arrayList3.get(i);
                    na1 na1Var = new na1(2, true);
                    na1Var.d = aa1Var;
                    arrayList2.add(na1Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
