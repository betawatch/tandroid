// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t34 extends jlb {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ u34 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t34(u34 u34Var, Context context, int i, z6c z6cVar, boolean z) {
        super(i, z6cVar, context);
        this.L3 = u34Var;
        this.K3 = z;
    }

    @Override // jlb
    public final glb[] N1(glb[] glbVarArr) {
        if (glbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= glbVarArr.length) {
                    i = -1;
                    break;
                }
                glb glbVar = glbVarArr[i];
                if (glbVar != null && glbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = glbVarArr.length;
                glb[] glbVarArr2 = new glb[length];
                glbVarArr2[0] = glbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    glbVarArr2[i2] = glbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return glbVarArr2;
            }
        }
        return glbVarArr;
    }

    @Override // jlb
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
