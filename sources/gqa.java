// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gqa extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ gqa(ViewGroup viewGroup, Object obj, byte b) {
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
                gra graVar = (gra) obj;
                fg9 adapter = graVar.n.getAdapter();
                nsa nsaVar = (nsa) viewGroup;
                hsa hsaVar = nsaVar.L;
                if (adapter == hsaVar) {
                    if (hsaVar.d(i) == 2) {
                        return graVar.r.J;
                    }
                    return 1;
                }
                if (nsaVar.D1(adapter) == -1) {
                    return 1;
                }
                ((ksa) adapter).getClass();
                return 1;
            case 1:
                njc njcVar = (njc) obj;
                kjc kjcVar = ((pjc) viewGroup).h3;
                if (kjcVar == null) {
                    return njcVar.J;
                }
                zhc G = kjcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? njcVar.J : i2;
            default:
                njc njcVar2 = (njc) obj;
                kjc kjcVar2 = ((pjc) viewGroup).h3;
                if (kjcVar2 == null) {
                    return njcVar2.J;
                }
                zhc G2 = kjcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? njcVar2.J : i3;
        }
    }
}
