// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class mo4 implements su3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ m53 b;

    public mo4(m53 m53Var, ArrayList arrayList) {
        this.b = m53Var;
        this.a = arrayList;
    }

    @Override // su3
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        ArrayList arrayList = nvaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(nvaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
