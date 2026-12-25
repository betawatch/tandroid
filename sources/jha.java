// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jha extends zq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ xia d;

    public /* synthetic */ jha(xia xiaVar, byte b) {
        this.c = b;
        this.d = xiaVar;
    }

    @Override // zq
    public final int i(int i) {
        int i2;
        byte b = this.c;
        xia xiaVar = this.d;
        switch (b) {
            case 0:
                return (xiaVar.A0.indexOfKey(i) >= 0 || xiaVar.D0.indexOfKey(i) >= 0 || i == xiaVar.f || i == xiaVar.H || i == xiaVar.n || i == xiaVar.h || i == xiaVar.w || i == xiaVar.a || i == xiaVar.y) ? xiaVar.v0.J : ((i < xiaVar.I || i >= xiaVar.J) && !xiaVar.U) ? 5 : 8;
            default:
                hia hiaVar = xiaVar.u0;
                int d = hiaVar.d(i);
                if (d == 6) {
                    return xiaVar.v0.J;
                }
                if (d == 5) {
                    return 8;
                }
                xia xiaVar2 = hiaVar.s;
                if (xiaVar2.d0 == 14) {
                    ArrayList arrayList = xiaVar2.G1;
                    if (arrayList != null && i >= (i2 = hiaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > hiaVar.c && (i - r0) - 1 < xiaVar2.H1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
