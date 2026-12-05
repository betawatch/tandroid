// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s6a extends lp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ g8a d;

    public /* synthetic */ s6a(g8a g8aVar, byte b) {
        this.c = b;
        this.d = g8aVar;
    }

    @Override // lp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        g8a g8aVar = this.d;
        switch (b) {
            case 0:
                return (g8aVar.x0.indexOfKey(i) >= 0 || g8aVar.A0.indexOfKey(i) >= 0 || i == g8aVar.f || i == g8aVar.E || i == g8aVar.n || i == g8aVar.h || i == g8aVar.w || i == g8aVar.a || i == g8aVar.y) ? g8aVar.s0.J : ((i < g8aVar.F || i >= g8aVar.G) && !g8aVar.R) ? 5 : 8;
            default:
                q7a q7aVar = g8aVar.r0;
                int d = q7aVar.d(i);
                if (d == 6) {
                    return g8aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                g8a g8aVar2 = q7aVar.s;
                if (g8aVar2.a0 == 14) {
                    ArrayList arrayList = g8aVar2.D1;
                    if (arrayList != null && i >= (i2 = q7aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > q7aVar.c && (i - r0) - 1 < g8aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
