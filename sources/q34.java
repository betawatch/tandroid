// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q34 extends bmb {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ r34 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(r34 r34Var, Context context, int i, krd krdVar, boolean z) {
        super(i, krdVar, context);
        this.L3 = r34Var;
        this.K3 = z;
    }

    @Override // bmb
    public final ylb[] N1(ylb[] ylbVarArr) {
        if (ylbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= ylbVarArr.length) {
                    i = -1;
                    break;
                }
                ylb ylbVar = ylbVarArr[i];
                if (ylbVar != null && ylbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = ylbVarArr.length;
                ylb[] ylbVarArr2 = new ylb[length];
                ylbVarArr2[0] = ylbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    ylbVarArr2[i2] = ylbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return ylbVarArr2;
            }
        }
        return ylbVarArr;
    }

    @Override // bmb
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
