// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jia extends zq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ xja d;

    public /* synthetic */ jia(xja xjaVar, byte b) {
        this.c = b;
        this.d = xjaVar;
    }

    @Override // zq
    public final int i(int i) {
        int i2;
        byte b = this.c;
        xja xjaVar = this.d;
        switch (b) {
            case 0:
                return (xjaVar.A0.indexOfKey(i) >= 0 || xjaVar.D0.indexOfKey(i) >= 0 || i == xjaVar.f || i == xjaVar.H || i == xjaVar.n || i == xjaVar.h || i == xjaVar.w || i == xjaVar.a || i == xjaVar.y) ? xjaVar.v0.J : ((i < xjaVar.I || i >= xjaVar.J) && !xjaVar.U) ? 5 : 8;
            default:
                ija ijaVar = xjaVar.u0;
                int d = ijaVar.d(i);
                if (d == 6) {
                    return xjaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                xja xjaVar2 = ijaVar.s;
                if (xjaVar2.d0 == 14) {
                    ArrayList arrayList = xjaVar2.G1;
                    if (arrayList != null && i >= (i2 = ijaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > ijaVar.c && (i - r0) - 1 < xjaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
