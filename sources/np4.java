// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class np4 implements nv3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ h63 b;

    public np4(h63 h63Var, ArrayList arrayList) {
        this.b = h63Var;
        this.a = arrayList;
    }

    @Override // nv3
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        ArrayList arrayList = jzaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(jzaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
