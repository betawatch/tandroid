// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nma extends kp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ nma(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // kp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                nna nnaVar = (nna) obj;
                rc9 adapter = nnaVar.n.getAdapter();
                toa toaVar = (toa) viewGroup;
                noa noaVar = toaVar.L;
                if (adapter == noaVar) {
                    if (noaVar.d(i) == 2) {
                        return nnaVar.r.J;
                    }
                    return 1;
                }
                if (toaVar.y1(adapter) == -1) {
                    return 1;
                }
                ((qoa) adapter).getClass();
                return 1;
            case 1:
                nfc nfcVar = (nfc) obj;
                kfc kfcVar = ((pfc) viewGroup).g3;
                if (kfcVar == null) {
                    return nfcVar.J;
                }
                bec G = kfcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? nfcVar.J : i2;
            default:
                nfc nfcVar2 = (nfc) obj;
                kfc kfcVar2 = ((pfc) viewGroup).g3;
                if (kfcVar2 == null) {
                    return nfcVar2.J;
                }
                bec G2 = kfcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? nfcVar2.J : i3;
        }
    }
}
