// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mqa extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ mqa(ViewGroup viewGroup, Object obj, byte b) {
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
                nra nraVar = (nra) obj;
                lg9 adapter = nraVar.n.getAdapter();
                tsa tsaVar = (tsa) viewGroup;
                nsa nsaVar = tsaVar.L;
                if (adapter == nsaVar) {
                    if (nsaVar.d(i) == 2) {
                        return nraVar.r.J;
                    }
                    return 1;
                }
                if (tsaVar.D1(adapter) == -1) {
                    return 1;
                }
                ((qsa) adapter).getClass();
                return 1;
            case 1:
                yjc yjcVar = (yjc) obj;
                vjc vjcVar = ((akc) viewGroup).h3;
                if (vjcVar == null) {
                    return yjcVar.J;
                }
                kic G = vjcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? yjcVar.J : i2;
            default:
                yjc yjcVar2 = (yjc) obj;
                vjc vjcVar2 = ((akc) viewGroup).h3;
                if (vjcVar2 == null) {
                    return yjcVar2.J;
                }
                kic G2 = vjcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? yjcVar2.J : i3;
        }
    }
}
