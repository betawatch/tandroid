// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kv1 extends ss8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qx1 c;

    public kv1(qx1 qx1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = qx1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Nb(i2, arrayList, z, z2);
    }

    @Override // ss8, ys8
    public final boolean T() {
        return false;
    }

    @Override // ss8, ys8
    public final oz5 k(int i) {
        return null;
    }

    @Override // ss8, ys8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ss8, ys8
    public final int D(int i, die dieVar) {
        return i;
    }
}
