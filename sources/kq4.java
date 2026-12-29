// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kq4 implements fw3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ k53 b;

    public kq4(k53 k53Var, ArrayList arrayList) {
        this.b = k53Var;
        this.a = arrayList;
    }

    @Override // fw3
    public final void a(sza szaVar, boolean z, float f, float f2) {
        ArrayList arrayList = szaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(szaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
