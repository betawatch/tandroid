// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class um4 implements dt3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ x33 b;

    public um4(x33 x33Var, ArrayList arrayList) {
        this.b = x33Var;
        this.a = arrayList;
    }

    @Override // dt3
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        ArrayList arrayList = ptaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(ptaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
