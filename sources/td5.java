// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class td5 extends zth {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ wd5 c;

    public td5(wd5 wd5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = wd5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // zth
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        wd5 wd5Var = this.c;
        if (i < size && i2 < wd5Var.e.size()) {
            return ((fd2) arrayList.get(i)).equals(wd5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = wd5Var.e;
        ArrayList arrayList3 = wd5Var.e;
        ArrayList arrayList4 = wd5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return z77.G1((i < arrayList.size() ? ((fd2) arrayList.get(i)).a : (xyb) arrayList5.get(size2)).peer) == z77.G1((i2 < arrayList3.size() ? ((fd2) arrayList3.get(i2)).a : (xyb) arrayList4.get(size3)).peer);
        }
        return z77.G1(((xyb) arrayList5.get(size2)).peer) == z77.G1(((xyb) arrayList4.get(size3)).peer);
    }

    @Override // zth
    public final int c() {
        wd5 wd5Var = this.c;
        return wd5Var.f.size() + wd5Var.e.size();
    }

    @Override // zth
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
