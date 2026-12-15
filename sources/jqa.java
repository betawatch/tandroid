// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jqa extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ jqa(ViewGroup viewGroup, Object obj, byte b) {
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
                kra kraVar = (kra) obj;
                ig9 adapter = kraVar.n.getAdapter();
                qsa qsaVar = (qsa) viewGroup;
                ksa ksaVar = qsaVar.L;
                if (adapter == ksaVar) {
                    if (ksaVar.d(i) == 2) {
                        return kraVar.r.J;
                    }
                    return 1;
                }
                if (qsaVar.D1(adapter) == -1) {
                    return 1;
                }
                ((nsa) adapter).getClass();
                return 1;
            case 1:
                ujc ujcVar = (ujc) obj;
                rjc rjcVar = ((wjc) viewGroup).h3;
                if (rjcVar == null) {
                    return ujcVar.J;
                }
                gic G = rjcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? ujcVar.J : i2;
            default:
                ujc ujcVar2 = (ujc) obj;
                rjc rjcVar2 = ((wjc) viewGroup).h3;
                if (rjcVar2 == null) {
                    return ujcVar2.J;
                }
                gic G2 = rjcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? ujcVar2.J : i3;
        }
    }
}
