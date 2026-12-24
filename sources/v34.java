// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v34 extends imb {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ w34 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v34(w34 w34Var, Context context, int i, h8c h8cVar, boolean z) {
        super(i, h8cVar, context);
        this.L3 = w34Var;
        this.K3 = z;
    }

    @Override // imb
    public final fmb[] M1(fmb[] fmbVarArr) {
        if (fmbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= fmbVarArr.length) {
                    i = -1;
                    break;
                }
                fmb fmbVar = fmbVarArr[i];
                if (fmbVar != null && fmbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = fmbVarArr.length;
                fmb[] fmbVarArr2 = new fmb[length];
                fmbVarArr2[0] = fmbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    fmbVarArr2[i2] = fmbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return fmbVarArr2;
            }
        }
        return fmbVarArr;
    }

    @Override // imb
    public final void P1(int i) {
        super.P1(i);
        this.L3.d(false);
    }
}
