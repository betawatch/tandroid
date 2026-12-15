// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cu1 extends ol8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gw1 c;

    public cu1(gw1 gw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = gw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ol8, ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.zb(i2, arrayList, z, z2);
    }

    @Override // ol8, ul8
    public final boolean T() {
        return false;
    }

    @Override // ol8, ul8
    public final tt5 k(int i) {
        return null;
    }

    @Override // ol8, ul8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ol8, ul8
    public final int D(int i, qoc qocVar) {
        return i;
    }
}
