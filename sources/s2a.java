// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s2a extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ g4a d;

    public /* synthetic */ s2a(g4a g4aVar, byte b) {
        this.c = b;
        this.d = g4aVar;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        g4a g4aVar = this.d;
        switch (b) {
            case 0:
                return (g4aVar.x0.indexOfKey(i) >= 0 || g4aVar.A0.indexOfKey(i) >= 0 || i == g4aVar.f || i == g4aVar.E || i == g4aVar.n || i == g4aVar.h || i == g4aVar.w || i == g4aVar.a || i == g4aVar.y) ? g4aVar.s0.J : ((i < g4aVar.F || i >= g4aVar.G) && !g4aVar.R) ? 5 : 8;
            default:
                q3a q3aVar = g4aVar.r0;
                int d = q3aVar.d(i);
                if (d == 6) {
                    return g4aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                g4a g4aVar2 = q3aVar.s;
                if (g4aVar2.a0 == 14) {
                    ArrayList arrayList = g4aVar2.D1;
                    if (arrayList != null && i >= (i2 = q3aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > q3aVar.c && (i - r0) - 1 < g4aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
