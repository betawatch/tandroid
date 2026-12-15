// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tz3 extends rcb {
    public final /* synthetic */ boolean I3;
    public final /* synthetic */ uz3 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz3(uz3 uz3Var, Context context, int i, ayb aybVar, boolean z) {
        super(i, aybVar, context);
        this.J3 = uz3Var;
        this.I3 = z;
    }

    @Override // rcb
    public final ocb[] L1(ocb[] ocbVarArr) {
        if (ocbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i >= ocbVarArr.length) {
                    i = -1;
                    break;
                }
                ocb ocbVar = ocbVarArr[i];
                if (ocbVar != null && ocbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = ocbVarArr.length;
                ocb[] ocbVarArr2 = new ocb[length];
                ocbVarArr2[0] = ocbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    ocbVarArr2[i2] = ocbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return ocbVarArr2;
            }
        }
        return ocbVarArr;
    }

    @Override // rcb
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
