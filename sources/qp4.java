// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class qp4 implements qv3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ h63 b;

    public qp4(h63 h63Var, ArrayList arrayList) {
        this.b = h63Var;
        this.a = arrayList;
    }

    @Override // qv3
    public final void a(pza pzaVar, boolean z, float f, float f2) {
        ArrayList arrayList = pzaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(pzaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
