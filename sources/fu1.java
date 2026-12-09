// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fu1 extends xk8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ kw1 c;

    public fu1(kw1 kw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = kw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override // xk8, dl8
    public final boolean T() {
        return false;
    }

    @Override // xk8, dl8
    public final zs5 k(int i) {
        return null;
    }

    @Override // xk8, dl8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // xk8, dl8
    public final int D(int i, gnc gncVar) {
        return i;
    }
}
