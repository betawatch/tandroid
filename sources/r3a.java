// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r3a extends yo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ f5a d;

    public /* synthetic */ r3a(f5a f5aVar, byte b) {
        this.c = b;
        this.d = f5aVar;
    }

    @Override // yo
    public final int i(int i) {
        int i2;
        byte b = this.c;
        f5a f5aVar = this.d;
        switch (b) {
            case 0:
                return (f5aVar.x0.indexOfKey(i) >= 0 || f5aVar.A0.indexOfKey(i) >= 0 || i == f5aVar.f || i == f5aVar.E || i == f5aVar.n || i == f5aVar.h || i == f5aVar.w || i == f5aVar.a || i == f5aVar.y) ? f5aVar.s0.J : ((i < f5aVar.F || i >= f5aVar.G) && !f5aVar.R) ? 5 : 8;
            default:
                p4a p4aVar = f5aVar.r0;
                int d = p4aVar.d(i);
                if (d == 6) {
                    return f5aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                f5a f5aVar2 = p4aVar.s;
                if (f5aVar2.a0 == 14) {
                    ArrayList arrayList = f5aVar2.D1;
                    if (arrayList != null && i >= (i2 = p4aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > p4aVar.c && (i - r0) - 1 < f5aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
