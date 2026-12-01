// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t4a extends xo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ h6a d;

    public /* synthetic */ t4a(h6a h6aVar, byte b) {
        this.c = b;
        this.d = h6aVar;
    }

    @Override // xo
    public final int i(int i) {
        int i2;
        byte b = this.c;
        h6a h6aVar = this.d;
        switch (b) {
            case 0:
                return (h6aVar.x0.indexOfKey(i) >= 0 || h6aVar.A0.indexOfKey(i) >= 0 || i == h6aVar.f || i == h6aVar.E || i == h6aVar.n || i == h6aVar.h || i == h6aVar.w || i == h6aVar.a || i == h6aVar.y) ? h6aVar.s0.J : ((i < h6aVar.F || i >= h6aVar.G) && !h6aVar.R) ? 5 : 8;
            default:
                r5a r5aVar = h6aVar.r0;
                int d = r5aVar.d(i);
                if (d == 6) {
                    return h6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                h6a h6aVar2 = r5aVar.s;
                if (h6aVar2.a0 == 14) {
                    ArrayList arrayList = h6aVar2.D1;
                    if (arrayList != null && i >= (i2 = r5aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > r5aVar.c && (i - r0) - 1 < h6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
