// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sz3 extends qcb {
    public final /* synthetic */ boolean I3;
    public final /* synthetic */ tz3 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz3(tz3 tz3Var, Context context, int i, yxb yxbVar, boolean z) {
        super(i, yxbVar, context);
        this.J3 = tz3Var;
        this.I3 = z;
    }

    @Override // qcb
    public final ncb[] L1(ncb[] ncbVarArr) {
        if (ncbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i >= ncbVarArr.length) {
                    i = -1;
                    break;
                }
                ncb ncbVar = ncbVarArr[i];
                if (ncbVar != null && ncbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = ncbVarArr.length;
                ncb[] ncbVarArr2 = new ncb[length];
                ncbVarArr2[0] = ncbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    ncbVarArr2[i2] = ncbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return ncbVarArr2;
            }
        }
        return ncbVarArr;
    }

    @Override // qcb
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
