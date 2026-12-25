// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mu4 implements jz3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ m83 b;

    public mu4(m83 m83Var, ArrayList arrayList) {
        this.b = m83Var;
        this.a = arrayList;
    }

    @Override // jz3
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        ArrayList arrayList = h8bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(h8bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
