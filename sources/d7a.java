// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d7a extends qp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ r8a d;

    public /* synthetic */ d7a(r8a r8aVar, byte b) {
        this.c = b;
        this.d = r8aVar;
    }

    @Override // qp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        r8a r8aVar = this.d;
        switch (b) {
            case 0:
                return (r8aVar.x0.indexOfKey(i) >= 0 || r8aVar.A0.indexOfKey(i) >= 0 || i == r8aVar.f || i == r8aVar.E || i == r8aVar.n || i == r8aVar.h || i == r8aVar.w || i == r8aVar.a || i == r8aVar.y) ? r8aVar.s0.J : ((i < r8aVar.F || i >= r8aVar.G) && !r8aVar.R) ? 5 : 8;
            default:
                b8a b8aVar = r8aVar.r0;
                int d = b8aVar.d(i);
                if (d == 6) {
                    return r8aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                r8a r8aVar2 = b8aVar.s;
                if (r8aVar2.a0 == 14) {
                    ArrayList arrayList = r8aVar2.D1;
                    if (arrayList != null && i >= (i2 = b8aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > b8aVar.c && (i - r0) - 1 < r8aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
