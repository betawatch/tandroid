// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class fj8 implements us4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ fj8() {
    }

    @Override // us4
    public final Object invoke() {
        hba[] hbaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (hbaVarArr = (hba[]) arrayList.toArray(new hba[0])) == null) ? ckd.a : hbaVarArr;
            default:
                bgb bgbVar = bgb.a;
                return new s86(tq8.a);
        }
    }

    public /* synthetic */ fj8(gj8 gj8Var) {
    }
}
