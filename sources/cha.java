// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cha extends xq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ pia d;

    public /* synthetic */ cha(pia piaVar, byte b) {
        this.c = b;
        this.d = piaVar;
    }

    @Override // xq
    public final int i(int i) {
        int i2;
        byte b = this.c;
        pia piaVar = this.d;
        switch (b) {
            case 0:
                return (piaVar.A0.indexOfKey(i) >= 0 || piaVar.D0.indexOfKey(i) >= 0 || i == piaVar.f || i == piaVar.H || i == piaVar.n || i == piaVar.h || i == piaVar.w || i == piaVar.a || i == piaVar.y) ? piaVar.v0.J : ((i < piaVar.I || i >= piaVar.J) && !piaVar.U) ? 5 : 8;
            default:
                aia aiaVar = piaVar.u0;
                int d = aiaVar.d(i);
                if (d == 6) {
                    return piaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                pia piaVar2 = aiaVar.s;
                if (piaVar2.d0 == 14) {
                    ArrayList arrayList = piaVar2.G1;
                    if (arrayList != null && i >= (i2 = aiaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > aiaVar.c && (i - r0) - 1 < piaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
