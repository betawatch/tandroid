// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tz3 extends tcb {
    public final /* synthetic */ boolean I3;
    public final /* synthetic */ uz3 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz3(uz3 uz3Var, Context context, int i, cyb cybVar, boolean z) {
        super(i, cybVar, context);
        this.J3 = uz3Var;
        this.I3 = z;
    }

    @Override // tcb
    public final qcb[] L1(qcb[] qcbVarArr) {
        if (qcbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i >= qcbVarArr.length) {
                    i = -1;
                    break;
                }
                qcb qcbVar = qcbVarArr[i];
                if (qcbVar != null && qcbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = qcbVarArr.length;
                qcb[] qcbVarArr2 = new qcb[length];
                qcbVarArr2[0] = qcbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    qcbVarArr2[i2] = qcbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return qcbVarArr2;
            }
        }
        return qcbVarArr;
    }

    @Override // tcb
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
