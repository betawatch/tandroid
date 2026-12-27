// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ga1 extends fa1 {
    public final ArrayList f;
    public final /* synthetic */ ta1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(ta1 ta1Var, int i) {
        super(i);
        this.h = ta1Var;
        this.f = new ArrayList();
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return !(this instanceof oa1);
    }

    @Override // fa1
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        aa1 aa1Var = this.h.h;
        if (aa1Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? aa1Var.d : b == 2 ? aa1Var.e : b == 3 ? aa1Var.f : b == 5 ? aa1Var.g : b == 4 ? aa1Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    z91 z91Var = (z91) arrayList3.get(i);
                    ma1 ma1Var = new ma1(2, true);
                    ma1Var.d = z91Var;
                    arrayList2.add(ma1Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
