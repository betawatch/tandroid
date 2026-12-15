// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cu1 extends ul8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gw1 c;

    public cu1(gw1 gw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = gw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.zb(i2, arrayList, z, z2);
    }

    @Override // ul8, am8
    public final boolean T() {
        return false;
    }

    @Override // ul8, am8
    public final yt5 k(int i) {
        return null;
    }

    @Override // ul8, am8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ul8, am8
    public final int D(int i, bpc bpcVar) {
        return i;
    }
}
