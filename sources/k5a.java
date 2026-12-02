// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class k5a extends kp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ y6a d;

    public /* synthetic */ k5a(y6a y6aVar, byte b) {
        this.c = b;
        this.d = y6aVar;
    }

    @Override // kp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        y6a y6aVar = this.d;
        switch (b) {
            case 0:
                return (y6aVar.x0.indexOfKey(i) >= 0 || y6aVar.A0.indexOfKey(i) >= 0 || i == y6aVar.f || i == y6aVar.E || i == y6aVar.n || i == y6aVar.h || i == y6aVar.w || i == y6aVar.a || i == y6aVar.y) ? y6aVar.s0.J : ((i < y6aVar.F || i >= y6aVar.G) && !y6aVar.R) ? 5 : 8;
            default:
                i6a i6aVar = y6aVar.r0;
                int d = i6aVar.d(i);
                if (d == 6) {
                    return y6aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                y6a y6aVar2 = i6aVar.s;
                if (y6aVar2.a0 == 14) {
                    ArrayList arrayList = y6aVar2.D1;
                    if (arrayList != null && i >= (i2 = i6aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > i6aVar.c && (i - r0) - 1 < y6aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
