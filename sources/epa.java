// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class epa extends xp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ epa(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // xp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                eqa eqaVar = (eqa) obj;
                mf9 adapter = eqaVar.n.getAdapter();
                kra kraVar = (kra) viewGroup;
                era eraVar = kraVar.L;
                if (adapter == eraVar) {
                    if (eraVar.d(i) == 2) {
                        return eqaVar.r.J;
                    }
                    return 1;
                }
                if (kraVar.D1(adapter) == -1) {
                    return 1;
                }
                ((hra) adapter).getClass();
                return 1;
            case 1:
                eic eicVar = (eic) obj;
                bic bicVar = ((gic) viewGroup).h3;
                if (bicVar == null) {
                    return eicVar.J;
                }
                sgc G = bicVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? eicVar.J : i2;
            default:
                eic eicVar2 = (eic) obj;
                bic bicVar2 = ((gic) viewGroup).h3;
                if (bicVar2 == null) {
                    return eicVar2.J;
                }
                sgc G2 = bicVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? eicVar2.J : i3;
        }
    }
}
