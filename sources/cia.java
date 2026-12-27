// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cia extends xq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ pja d;

    public /* synthetic */ cia(pja pjaVar, byte b) {
        this.c = b;
        this.d = pjaVar;
    }

    @Override // xq
    public final int i(int i) {
        int i2;
        byte b = this.c;
        pja pjaVar = this.d;
        switch (b) {
            case 0:
                return (pjaVar.A0.indexOfKey(i) >= 0 || pjaVar.D0.indexOfKey(i) >= 0 || i == pjaVar.f || i == pjaVar.H || i == pjaVar.n || i == pjaVar.h || i == pjaVar.w || i == pjaVar.a || i == pjaVar.y) ? pjaVar.v0.J : ((i < pjaVar.I || i >= pjaVar.J) && !pjaVar.U) ? 5 : 8;
            default:
                aja ajaVar = pjaVar.u0;
                int d = ajaVar.d(i);
                if (d == 6) {
                    return pjaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                pja pjaVar2 = ajaVar.s;
                if (pjaVar2.d0 == 14) {
                    ArrayList arrayList = pjaVar2.G1;
                    if (arrayList != null && i >= (i2 = ajaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > ajaVar.c && (i - r0) - 1 < pjaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
