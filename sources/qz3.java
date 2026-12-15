// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qz3 extends ncb {
    public final /* synthetic */ boolean I3;
    public final /* synthetic */ rz3 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz3(rz3 rz3Var, Context context, int i, rxb rxbVar, boolean z) {
        super(i, rxbVar, context);
        this.J3 = rz3Var;
        this.I3 = z;
    }

    @Override // ncb
    public final kcb[] L1(kcb[] kcbVarArr) {
        if (kcbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i >= kcbVarArr.length) {
                    i = -1;
                    break;
                }
                kcb kcbVar = kcbVarArr[i];
                if (kcbVar != null && kcbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = kcbVarArr.length;
                kcb[] kcbVarArr2 = new kcb[length];
                kcbVarArr2[0] = kcbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    kcbVarArr2[i2] = kcbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return kcbVarArr2;
            }
        }
        return kcbVarArr;
    }

    @Override // ncb
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
