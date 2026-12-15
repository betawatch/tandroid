// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qp4 implements qv3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ h63 b;

    public qp4(h63 h63Var, ArrayList arrayList) {
        this.b = h63Var;
        this.a = arrayList;
    }

    @Override // qv3
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        ArrayList arrayList = nzaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(nzaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
