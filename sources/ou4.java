// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ou4 implements lz3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ o83 b;

    public ou4(o83 o83Var, ArrayList arrayList) {
        this.b = o83Var;
        this.a = arrayList;
    }

    @Override // lz3
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        ArrayList arrayList = g9bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(g9bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
