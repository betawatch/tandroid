// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q7a extends xp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ e9a d;

    public /* synthetic */ q7a(e9a e9aVar, byte b) {
        this.c = b;
        this.d = e9aVar;
    }

    @Override // xp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        e9a e9aVar = this.d;
        switch (b) {
            case 0:
                return (e9aVar.x0.indexOfKey(i) >= 0 || e9aVar.A0.indexOfKey(i) >= 0 || i == e9aVar.f || i == e9aVar.E || i == e9aVar.n || i == e9aVar.h || i == e9aVar.w || i == e9aVar.a || i == e9aVar.y) ? e9aVar.s0.J : ((i < e9aVar.F || i >= e9aVar.G) && !e9aVar.R) ? 5 : 8;
            default:
                o8a o8aVar = e9aVar.r0;
                int d = o8aVar.d(i);
                if (d == 6) {
                    return e9aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                e9a e9aVar2 = o8aVar.s;
                if (e9aVar2.a0 == 14) {
                    ArrayList arrayList = e9aVar2.D1;
                    if (arrayList != null && i >= (i2 = o8aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > o8aVar.c && (i - r0) - 1 < e9aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
