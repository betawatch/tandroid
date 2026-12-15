// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a9a extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ paa d;

    public /* synthetic */ a9a(paa paaVar, byte b) {
        this.c = b;
        this.d = paaVar;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        paa paaVar = this.d;
        switch (b) {
            case 0:
                return (paaVar.x0.indexOfKey(i) >= 0 || paaVar.A0.indexOfKey(i) >= 0 || i == paaVar.f || i == paaVar.E || i == paaVar.n || i == paaVar.h || i == paaVar.w || i == paaVar.a || i == paaVar.y) ? paaVar.s0.J : ((i < paaVar.F || i >= paaVar.G) && !paaVar.R) ? 5 : 8;
            default:
                y9a y9aVar = paaVar.r0;
                int d = y9aVar.d(i);
                if (d == 6) {
                    return paaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                paa paaVar2 = y9aVar.s;
                if (paaVar2.a0 == 14) {
                    ArrayList arrayList = paaVar2.D1;
                    if (arrayList != null && i >= (i2 = y9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > y9aVar.c && (i - r0) - 1 < paaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
