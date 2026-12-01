// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class by3 extends t7b {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ cy3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by3(cy3 cy3Var, Context context, int i, ysb ysbVar, boolean z) {
        super(i, ysbVar, context);
        this.I3 = cy3Var;
        this.H3 = z;
    }

    @Override // t7b
    public final q7b[] K1(q7b[] q7bVarArr) {
        if (q7bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= q7bVarArr.length) {
                    i = -1;
                    break;
                }
                q7b q7bVar = q7bVarArr[i];
                if (q7bVar != null && q7bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = q7bVarArr.length;
                q7b[] q7bVarArr2 = new q7b[length];
                q7bVarArr2[0] = q7bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    q7bVarArr2[i2] = q7bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return q7bVarArr2;
            }
        }
        return q7bVarArr;
    }

    @Override // t7b
    public final void N1(int i) {
        super.N1(i);
        this.I3.d(false);
    }
}
