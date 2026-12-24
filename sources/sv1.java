// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sv1 extends wt8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yx1 c;

    public sv1(yx1 yx1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = yx1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Jb(i2, arrayList, z, z2);
    }

    @Override // wt8, cu8
    public final boolean T() {
        return false;
    }

    @Override // wt8, cu8
    public final zz5 k(int i) {
        return null;
    }

    @Override // wt8, cu8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // wt8, cu8
    public final int D(int i, n0d n0dVar) {
        return i;
    }
}
