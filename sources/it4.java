// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class it4 implements dy3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ k73 b;

    public it4(k73 k73Var, ArrayList arrayList) {
        this.b = k73Var;
        this.a = arrayList;
    }

    @Override // dy3
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        ArrayList arrayList = j7bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(j7bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
