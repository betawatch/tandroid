// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uy3 extends m8b {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ vy3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy3(vy3 vy3Var, Context context, int i, rtb rtbVar, boolean z) {
        super(i, rtbVar, context);
        this.I3 = vy3Var;
        this.H3 = z;
    }

    @Override // m8b
    public final j8b[] L1(j8b[] j8bVarArr) {
        if (j8bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= j8bVarArr.length) {
                    i = -1;
                    break;
                }
                j8b j8bVar = j8bVarArr[i];
                if (j8bVar != null && j8bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = j8bVarArr.length;
                j8b[] j8bVarArr2 = new j8b[length];
                j8bVarArr2[0] = j8bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    j8bVarArr2[i2] = j8bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return j8bVarArr2;
            }
        }
        return j8bVarArr;
    }

    @Override // m8b
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
