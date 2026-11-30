// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class pm4 implements zs3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ v33 b;

    public pm4(v33 v33Var, ArrayList arrayList) {
        this.b = v33Var;
        this.a = arrayList;
    }

    @Override // zs3
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        ArrayList arrayList = hsaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(hsaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
