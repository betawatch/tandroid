// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fp8 implements uw4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ fp8() {
    }

    @Override // uw4
    public final Object invoke() {
        uga[] ugaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (ugaVarArr = (uga[]) arrayList.toArray(new uga[0])) == null) ? reg.a : ugaVarArr;
            default:
                flb flbVar = flb.a;
                return new pd6(sw8.a);
        }
    }

    public /* synthetic */ fp8(gp8 gp8Var) {
    }
}
