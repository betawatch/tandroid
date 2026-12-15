// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kp8 implements ov4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ kp8() {
    }

    @Override // ov4
    public final Object invoke() {
        lha[] lhaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (lhaVarArr = (lha[]) arrayList.toArray(new lha[0])) == null) ? lrd.a : lhaVarArr;
            default:
                vmb vmbVar = vmb.a;
                return new id6(yw8.a);
        }
    }

    public /* synthetic */ kp8(lp8 lp8Var) {
    }
}
