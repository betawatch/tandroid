// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class jl8 implements qt4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ jl8() {
    }

    @Override // qt4
    public final Object invoke() {
        mda[] mdaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (mdaVarArr = (mda[]) arrayList.toArray(new mda[0])) == null) ? nmd.a : mdaVarArr;
            default:
                eib eibVar = eib.a;
                return new y96(zs8.a);
        }
    }

    public /* synthetic */ jl8(kl8 kl8Var) {
    }
}
