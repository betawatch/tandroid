// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qg5 extends klh {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ tg5 c;

    public qg5(tg5 tg5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = tg5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // klh
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        tg5 tg5Var = this.c;
        if (i < size && i2 < tg5Var.e.size()) {
            return ((pe2) arrayList.get(i)).equals(tg5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = tg5Var.e;
        ArrayList arrayList3 = tg5Var.e;
        ArrayList arrayList4 = tg5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return dc7.G1((i < arrayList.size() ? ((pe2) arrayList.get(i)).a : (u3c) arrayList5.get(size2)).peer) == dc7.G1((i2 < arrayList3.size() ? ((pe2) arrayList3.get(i2)).a : (u3c) arrayList4.get(size3)).peer);
        }
        return dc7.G1(((u3c) arrayList5.get(size2)).peer) == dc7.G1(((u3c) arrayList4.get(size3)).peer);
    }

    @Override // klh
    public final int c() {
        tg5 tg5Var = this.c;
        return tg5Var.f.size() + tg5Var.e.size();
    }

    @Override // klh
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
