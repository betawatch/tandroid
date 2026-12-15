// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u8a extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ jaa d;

    public /* synthetic */ u8a(jaa jaaVar, byte b) {
        this.c = b;
        this.d = jaaVar;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        jaa jaaVar = this.d;
        switch (b) {
            case 0:
                return (jaaVar.x0.indexOfKey(i) >= 0 || jaaVar.A0.indexOfKey(i) >= 0 || i == jaaVar.f || i == jaaVar.E || i == jaaVar.n || i == jaaVar.h || i == jaaVar.w || i == jaaVar.a || i == jaaVar.y) ? jaaVar.s0.J : ((i < jaaVar.F || i >= jaaVar.G) && !jaaVar.R) ? 5 : 8;
            default:
                s9a s9aVar = jaaVar.r0;
                int d = s9aVar.d(i);
                if (d == 6) {
                    return jaaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                jaa jaaVar2 = s9aVar.s;
                if (jaaVar2.a0 == 14) {
                    ArrayList arrayList = jaaVar2.D1;
                    if (arrayList != null && i >= (i2 = s9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > s9aVar.c && (i - r0) - 1 < jaaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
