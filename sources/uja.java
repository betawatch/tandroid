// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uja extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ uja(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                uka ukaVar = (uka) obj;
                aa9 adapter = ukaVar.n.getAdapter();
                zla zlaVar = (zla) viewGroup;
                tla tlaVar = zlaVar.L;
                if (adapter == tlaVar) {
                    if (tlaVar.d(i) == 2) {
                        return ukaVar.r.J;
                    }
                    return 1;
                }
                if (zlaVar.y1(adapter) == -1) {
                    return 1;
                }
                ((wla) adapter).getClass();
                return 1;
            case 1:
                qcc qccVar = (qcc) obj;
                ncc nccVar = ((scc) viewGroup).g3;
                if (nccVar == null) {
                    return qccVar.J;
                }
                ebc G = nccVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? qccVar.J : i2;
            default:
                qcc qccVar2 = (qcc) obj;
                ncc nccVar2 = ((scc) viewGroup).g3;
                if (nccVar2 == null) {
                    return qccVar2.J;
                }
                ebc G2 = nccVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? qccVar2.J : i3;
        }
    }
}
