// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class caa extends kq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ qba d;

    public /* synthetic */ caa(qba qbaVar, byte b) {
        this.c = b;
        this.d = qbaVar;
    }

    @Override // kq
    public final int i(int i) {
        int i2;
        byte b = this.c;
        qba qbaVar = this.d;
        switch (b) {
            case 0:
                return (qbaVar.A0.indexOfKey(i) >= 0 || qbaVar.D0.indexOfKey(i) >= 0 || i == qbaVar.f || i == qbaVar.H || i == qbaVar.n || i == qbaVar.h || i == qbaVar.w || i == qbaVar.a || i == qbaVar.y) ? qbaVar.v0.J : ((i < qbaVar.I || i >= qbaVar.J) && !qbaVar.U) ? 5 : 8;
            default:
                bba bbaVar = qbaVar.u0;
                int d = bbaVar.d(i);
                if (d == 6) {
                    return qbaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                qba qbaVar2 = bbaVar.s;
                if (qbaVar2.d0 == 14) {
                    ArrayList arrayList = qbaVar2.G1;
                    if (arrayList != null && i >= (i2 = bbaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > bbaVar.c && (i - r0) - 1 < qbaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
