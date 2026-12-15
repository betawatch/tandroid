// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kqa extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ kqa(ViewGroup viewGroup, Object obj, byte b) {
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
                lra lraVar = (lra) obj;
                jg9 adapter = lraVar.n.getAdapter();
                rsa rsaVar = (rsa) viewGroup;
                lsa lsaVar = rsaVar.L;
                if (adapter == lsaVar) {
                    if (lsaVar.d(i) == 2) {
                        return lraVar.r.J;
                    }
                    return 1;
                }
                if (rsaVar.D1(adapter) == -1) {
                    return 1;
                }
                ((osa) adapter).getClass();
                return 1;
            case 1:
                wjc wjcVar = (wjc) obj;
                tjc tjcVar = ((yjc) viewGroup).h3;
                if (tjcVar == null) {
                    return wjcVar.J;
                }
                iic G = tjcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? wjcVar.J : i2;
            default:
                wjc wjcVar2 = (wjc) obj;
                tjc tjcVar2 = ((yjc) viewGroup).h3;
                if (tjcVar2 == null) {
                    return wjcVar2.J;
                }
                iic G2 = tjcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? wjcVar2.J : i3;
        }
    }
}
