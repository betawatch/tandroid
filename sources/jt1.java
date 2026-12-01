// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jt1 extends lh8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ov1 c;

    public jt1(ov1 ov1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = ov1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override // lh8, rh8
    public final boolean T() {
        return false;
    }

    @Override // lh8, rh8
    public final lq5 k(int i) {
        return null;
    }

    @Override // lh8, rh8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // lh8, rh8
    public final int D(int i, vjc vjcVar) {
        return i;
    }
}
