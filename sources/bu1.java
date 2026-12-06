// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bu1 extends qj8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gw1 c;

    public bu1(gw1 gw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = gw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override // qj8, wj8
    public final boolean T() {
        return false;
    }

    @Override // qj8, wj8
    public final vr5 k(int i) {
        return null;
    }

    @Override // qj8, wj8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // qj8, wj8
    public final int D(int i, lmc lmcVar) {
        return i;
    }
}
