// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b4a extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ q5a d;

    public /* synthetic */ b4a(q5a q5aVar, byte b) {
        this.c = b;
        this.d = q5aVar;
    }

    @Override // mq
    public final int i(int i) {
        int i2;
        byte b = this.c;
        q5a q5aVar = this.d;
        switch (b) {
            case 0:
                return (q5aVar.A0.indexOfKey(i) >= 0 || q5aVar.D0.indexOfKey(i) >= 0 || i == q5aVar.f || i == q5aVar.H || i == q5aVar.n || i == q5aVar.h || i == q5aVar.w || i == q5aVar.a || i == q5aVar.y) ? q5aVar.v0.J : ((i < q5aVar.I || i >= q5aVar.J) && !q5aVar.U) ? 5 : 8;
            default:
                a5a a5aVar = q5aVar.u0;
                int d = a5aVar.d(i);
                if (d == 6) {
                    return q5aVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                q5a q5aVar2 = a5aVar.s;
                if (q5aVar2.d0 == 14) {
                    ArrayList arrayList = q5aVar2.G1;
                    if (arrayList != null && i >= (i2 = a5aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > a5aVar.c && (i - r0) - 1 < q5aVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
