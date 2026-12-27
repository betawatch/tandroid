// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gu4 implements ez3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ e83 b;

    public gu4(e83 e83Var, ArrayList arrayList) {
        this.b = e83Var;
        this.a = arrayList;
    }

    @Override // ez3
    public final void a(a8b a8bVar, boolean z, float f, float f2) {
        ArrayList arrayList = a8bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(a8bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
