// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kx3 extends l0b {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ lx3 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx3(lx3 lx3Var, Context context, int i, ave aveVar, boolean z) {
        super(i, aveVar, context);
        this.L3 = lx3Var;
        this.K3 = z;
    }

    @Override // l0b
    public final j0b[] N1(j0b[] j0bVarArr) {
        if (j0bVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= j0bVarArr.length) {
                    i = -1;
                    break;
                }
                j0b j0bVar = j0bVarArr[i];
                if (j0bVar != null && j0bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = j0bVarArr.length;
                j0b[] j0bVarArr2 = new j0b[length];
                j0bVarArr2[0] = j0bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    j0bVarArr2[i2] = j0bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return j0bVarArr2;
            }
        }
        return j0bVarArr;
    }

    @Override // l0b
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
