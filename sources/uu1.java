// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uu1 extends js8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ zw1 c;

    public uu1(zw1 zw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = zw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Gb(i2, arrayList, z, z2);
    }

    @Override // js8, ps8
    public final boolean T() {
        return false;
    }

    @Override // js8, ps8
    public final sy5 k(int i) {
        return null;
    }

    @Override // js8, ps8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // js8, ps8
    public final int D(int i, byc bycVar) {
        return i;
    }
}
