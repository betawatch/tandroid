// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class bp4 implements bv3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ v53 b;

    public bp4(v53 v53Var, ArrayList arrayList) {
        this.b = v53Var;
        this.a = arrayList;
    }

    @Override // bv3
    public final void a(fya fyaVar, boolean z, float f, float f2) {
        ArrayList arrayList = fyaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(fyaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
