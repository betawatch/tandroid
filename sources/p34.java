// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p34 extends clb {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ q34 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p34(q34 q34Var, Context context, int i, bqd bqdVar, boolean z) {
        super(i, bqdVar, context);
        this.L3 = q34Var;
        this.K3 = z;
    }

    @Override // clb
    public final zkb[] N1(zkb[] zkbVarArr) {
        if (zkbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= zkbVarArr.length) {
                    i = -1;
                    break;
                }
                zkb zkbVar = zkbVarArr[i];
                if (zkbVar != null && zkbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = zkbVarArr.length;
                zkb[] zkbVarArr2 = new zkb[length];
                zkbVarArr2[0] = zkbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    zkbVarArr2[i2] = zkbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return zkbVarArr2;
            }
        }
        return zkbVarArr;
    }

    @Override // clb
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
