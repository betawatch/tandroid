// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class i81 extends h81 {
    public final ArrayList f;
    public final /* synthetic */ v81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(v81 v81Var, int i) {
        super(i);
        this.h = v81Var;
        this.f = new ArrayList();
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return !(this instanceof q81);
    }

    @Override // h81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        c81 c81Var = this.h.h;
        if (c81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? c81Var.d : b == 2 ? c81Var.e : b == 3 ? c81Var.f : b == 5 ? c81Var.g : b == 4 ? c81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    b81 b81Var = (b81) arrayList3.get(i);
                    o81 o81Var = new o81(2, true);
                    o81Var.d = b81Var;
                    arrayList2.add(o81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
