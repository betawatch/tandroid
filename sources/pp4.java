// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class pp4 implements pv3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ h63 b;

    public pp4(h63 h63Var, ArrayList arrayList) {
        this.b = h63Var;
        this.a = arrayList;
    }

    @Override // pv3
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        ArrayList arrayList = mzaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(mzaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
