// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lv1 extends st8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rx1 c;

    public lv1(rx1 rx1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = rx1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Nb(i2, arrayList, z, z2);
    }

    @Override // st8, yt8
    public final boolean T() {
        return false;
    }

    @Override // st8, yt8
    public final qz5 k(int i) {
        return null;
    }

    @Override // st8, yt8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // st8, yt8
    public final int D(int i, sje sjeVar) {
        return i;
    }
}
