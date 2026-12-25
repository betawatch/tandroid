// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class la1 extends ka1 {
    public final ArrayList f;
    public final /* synthetic */ ya1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la1(ya1 ya1Var, int i) {
        super(i);
        this.h = ya1Var;
        this.f = new ArrayList();
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return !(this instanceof ta1);
    }

    @Override // ka1
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        fa1 fa1Var = this.h.h;
        if (fa1Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? fa1Var.d : b == 2 ? fa1Var.e : b == 3 ? fa1Var.f : b == 5 ? fa1Var.g : b == 4 ? fa1Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ea1 ea1Var = (ea1) arrayList3.get(i);
                    ra1 ra1Var = new ra1(2, true);
                    ra1Var.d = ea1Var;
                    arrayList2.add(ra1Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
