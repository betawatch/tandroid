// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class c91 extends b91 {
    public final ArrayList f;
    public final /* synthetic */ p91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(p91 p91Var, int i) {
        super(i);
        this.h = p91Var;
        this.f = new ArrayList();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return !(this instanceof k91);
    }

    @Override // b91
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        w81 w81Var = this.h.h;
        if (w81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? w81Var.d : b == 2 ? w81Var.e : b == 3 ? w81Var.f : b == 5 ? w81Var.g : b == 4 ? w81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    v81 v81Var = (v81) arrayList3.get(i);
                    i91 i91Var = new i91(2, true);
                    i91Var.d = v81Var;
                    arrayList2.add(i91Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
