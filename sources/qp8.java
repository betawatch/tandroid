// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qp8 implements tv4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ qp8() {
    }

    @Override // tv4
    public final Object invoke() {
        rha[] rhaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (rhaVarArr = (rha[]) arrayList.toArray(new rha[0])) == null) ? zrd.a : rhaVarArr;
            default:
                hnb hnbVar = hnb.a;
                return new nd6(ex8.a);
        }
    }

    public /* synthetic */ qp8(rp8 rp8Var) {
    }
}
