// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cu1 extends nk8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ hw1 c;

    public cu1(hw1 hw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = hw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Db(i2, arrayList, z, z2);
    }

    @Override // nk8, uk8
    public final boolean T() {
        return false;
    }

    @Override // nk8, uk8
    public final ys5 k(int i) {
        return null;
    }

    @Override // nk8, uk8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // nk8, uk8
    public final int D(int i, wmc wmcVar) {
        return i;
    }
}
