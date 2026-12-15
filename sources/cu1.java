// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cu1 extends sl8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gw1 c;

    public cu1(gw1 gw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = gw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.zb(i2, arrayList, z, z2);
    }

    @Override // sl8, yl8
    public final boolean T() {
        return false;
    }

    @Override // sl8, yl8
    public final wt5 k(int i) {
        return null;
    }

    @Override // sl8, yl8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // sl8, yl8
    public final int D(int i, zoc zocVar) {
        return i;
    }
}
