// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nja extends yo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ nja(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // yo
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                nka nkaVar = (nka) obj;
                r99 adapter = nkaVar.n.getAdapter();
                sla slaVar = (sla) viewGroup;
                mla mlaVar = slaVar.L;
                if (adapter == mlaVar) {
                    if (mlaVar.d(i) == 2) {
                        return nkaVar.r.J;
                    }
                    return 1;
                }
                if (slaVar.y1(adapter) == -1) {
                    return 1;
                }
                ((pla) adapter).getClass();
                return 1;
            case 1:
                fcc fccVar = (fcc) obj;
                ccc cccVar = ((hcc) viewGroup).g3;
                if (cccVar == null) {
                    return fccVar.J;
                }
                tac G = cccVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? fccVar.J : i2;
            default:
                fcc fccVar2 = (fcc) obj;
                ccc cccVar2 = ((hcc) viewGroup).g3;
                if (cccVar2 == null) {
                    return fccVar2.J;
                }
                tac G2 = cccVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? fccVar2.J : i3;
        }
    }
}
