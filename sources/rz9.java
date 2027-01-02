// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rz9 extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ d1a d;

    public /* synthetic */ rz9(d1a d1aVar, byte b) {
        this.c = b;
        this.d = d1aVar;
    }

    @Override // mq
    public final int i(int i) {
        int i2;
        byte b = this.c;
        d1a d1aVar = this.d;
        switch (b) {
            case 0:
                return (d1aVar.A0.indexOfKey(i) >= 0 || d1aVar.D0.indexOfKey(i) >= 0 || i == d1aVar.f || i == d1aVar.H || i == d1aVar.n || i == d1aVar.h || i == d1aVar.w || i == d1aVar.a || i == d1aVar.y) ? d1aVar.v0.J : ((i < d1aVar.I || i >= d1aVar.J) && !d1aVar.U) ? 5 : 8;
            default:
                o0a o0aVar = d1aVar.u0;
                int d = o0aVar.d(i);
                if (d == 6) {
                    return d1aVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                d1a d1aVar2 = o0aVar.s;
                if (d1aVar2.d0 == 14) {
                    ArrayList arrayList = d1aVar2.G1;
                    if (arrayList != null && i >= (i2 = o0aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > o0aVar.c && (i - r0) - 1 < d1aVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
