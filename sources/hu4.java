// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hu4 implements fz3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ f83 b;

    public hu4(f83 f83Var, ArrayList arrayList) {
        this.b = f83Var;
        this.a = arrayList;
    }

    @Override // fz3
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        ArrayList arrayList = z8bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(z8bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
