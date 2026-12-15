// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cu1 extends rl8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gw1 c;

    public cu1(gw1 gw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = gw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.zb(i2, arrayList, z, z2);
    }

    @Override // rl8, xl8
    public final boolean T() {
        return false;
    }

    @Override // rl8, xl8
    public final vt5 k(int i) {
        return null;
    }

    @Override // rl8, xl8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // rl8, xl8
    public final int D(int i, xoc xocVar) {
        return i;
    }
}
