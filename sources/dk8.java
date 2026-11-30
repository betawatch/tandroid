// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dk8 implements us4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ dk8() {
    }

    @Override // us4
    public final Object invoke() {
        hca[] hcaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (hcaVarArr = (hca[]) arrayList.toArray(new hca[0])) == null) ? jld.a : hcaVarArr;
            default:
                ygb ygbVar = ygb.a;
                return new a96(ur8.a);
        }
    }

    public /* synthetic */ dk8(ek8 ek8Var) {
    }
}
