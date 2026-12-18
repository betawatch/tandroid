// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uga extends zp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ iia d;

    public /* synthetic */ uga(iia iiaVar, byte b) {
        this.c = b;
        this.d = iiaVar;
    }

    @Override // zp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        iia iiaVar = this.d;
        switch (b) {
            case 0:
                return (iiaVar.A0.indexOfKey(i) >= 0 || iiaVar.D0.indexOfKey(i) >= 0 || i == iiaVar.f || i == iiaVar.H || i == iiaVar.n || i == iiaVar.h || i == iiaVar.w || i == iiaVar.a || i == iiaVar.y) ? iiaVar.v0.J : ((i < iiaVar.I || i >= iiaVar.J) && !iiaVar.U) ? 5 : 8;
            default:
                sha shaVar = iiaVar.u0;
                int d = shaVar.d(i);
                if (d == 6) {
                    return iiaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                iia iiaVar2 = shaVar.s;
                if (iiaVar2.d0 == 14) {
                    ArrayList arrayList = iiaVar2.G1;
                    if (arrayList != null && i >= (i2 = shaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > shaVar.c && (i - r0) - 1 < iiaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
