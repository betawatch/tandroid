// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class l81 extends k81 {
    public final ArrayList f;
    public final /* synthetic */ y81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l81(y81 y81Var, int i) {
        super(i);
        this.h = y81Var;
        this.f = new ArrayList();
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return !(this instanceof t81);
    }

    @Override // k81
    public void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        f81 f81Var = this.h.h;
        if (f81Var != null) {
            byte b = this.d;
            ArrayList arrayList3 = b == 1 ? f81Var.d : b == 2 ? f81Var.e : b == 3 ? f81Var.f : b == 5 ? f81Var.g : b == 4 ? f81Var.h : null;
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    e81 e81Var = (e81) arrayList3.get(i);
                    r81 r81Var = new r81(2, true);
                    r81Var.d = e81Var;
                    arrayList2.add(r81Var);
                }
            }
        }
        E(arrayList, arrayList2);
    }
}
