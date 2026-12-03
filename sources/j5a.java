// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j5a extends kp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ x6a d;

    public /* synthetic */ j5a(x6a x6aVar, byte b) {
        this.c = b;
        this.d = x6aVar;
    }

    @Override // kp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        x6a x6aVar = this.d;
        switch (b) {
            case 0:
                return (x6aVar.x0.indexOfKey(i) >= 0 || x6aVar.A0.indexOfKey(i) >= 0 || i == x6aVar.f || i == x6aVar.E || i == x6aVar.n || i == x6aVar.h || i == x6aVar.w || i == x6aVar.a || i == x6aVar.y) ? x6aVar.s0.J : ((i < x6aVar.F || i >= x6aVar.G) && !x6aVar.R) ? 5 : 8;
            default:
                h6a h6aVar = x6aVar.r0;
                int d = h6aVar.d(i);
                if (d == 6) {
                    return x6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                x6a x6aVar2 = h6aVar.s;
                if (x6aVar2.a0 == 14) {
                    ArrayList arrayList = x6aVar2.D1;
                    if (arrayList != null && i >= (i2 = h6aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > h6aVar.c && (i - r0) - 1 < x6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
