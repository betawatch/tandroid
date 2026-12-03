// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ko4 implements ru3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ l53 b;

    public ko4(l53 l53Var, ArrayList arrayList) {
        this.b = l53Var;
        this.a = arrayList;
    }

    @Override // ru3
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        ArrayList arrayList = mvaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(mvaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
