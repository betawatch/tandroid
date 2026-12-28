// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class og5 extends uhh {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ rg5 c;

    public og5(rg5 rg5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = rg5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // uhh
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        rg5 rg5Var = this.c;
        if (i < size && i2 < rg5Var.e.size()) {
            return ((oe2) arrayList.get(i)).equals(rg5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = rg5Var.e;
        ArrayList arrayList3 = rg5Var.e;
        ArrayList arrayList4 = rg5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return xa7.G1((i < arrayList.size() ? ((oe2) arrayList.get(i)).a : (d1c) arrayList5.get(size2)).peer) == xa7.G1((i2 < arrayList3.size() ? ((oe2) arrayList3.get(i2)).a : (d1c) arrayList4.get(size3)).peer);
        }
        return xa7.G1(((d1c) arrayList5.get(size2)).peer) == xa7.G1(((d1c) arrayList4.get(size3)).peer);
    }

    @Override // uhh
    public final int c() {
        rg5 rg5Var = this.c;
        return rg5Var.f.size() + rg5Var.e.size();
    }

    @Override // uhh
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
