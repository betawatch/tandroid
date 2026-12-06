// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class joa extends qp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ joa(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // qp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                jpa jpaVar = (jpa) obj;
                ie9 adapter = jpaVar.n.getAdapter();
                oqa oqaVar = (oqa) viewGroup;
                iqa iqaVar = oqaVar.L;
                if (adapter == iqaVar) {
                    if (iqaVar.d(i) == 2) {
                        return jpaVar.r.J;
                    }
                    return 1;
                }
                if (oqaVar.D1(adapter) == -1) {
                    return 1;
                }
                ((lqa) adapter).getClass();
                return 1;
            case 1:
                khc khcVar = (khc) obj;
                hhc hhcVar = ((mhc) viewGroup).h3;
                if (hhcVar == null) {
                    return khcVar.J;
                }
                yfc G = hhcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? khcVar.J : i2;
            default:
                khc khcVar2 = (khc) obj;
                hhc hhcVar2 = ((mhc) viewGroup).h3;
                if (hhcVar2 == null) {
                    return khcVar2.J;
                }
                yfc G2 = hhcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? khcVar2.J : i3;
        }
    }
}
