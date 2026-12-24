// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class op4 implements rv3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ c63 b;

    public op4(c63 c63Var, ArrayList arrayList) {
        this.b = c63Var;
        this.a = arrayList;
    }

    @Override // rv3
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        ArrayList arrayList = l1bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(l1bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
