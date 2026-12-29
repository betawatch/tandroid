// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o04 extends mcb {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ p04 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o04(p04 p04Var, Context context, int i, ule uleVar, boolean z) {
        super(i, uleVar, context);
        this.L3 = p04Var;
        this.K3 = z;
    }

    @Override // mcb
    public final jcb[] N1(jcb[] jcbVarArr) {
        if (jcbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= jcbVarArr.length) {
                    i = -1;
                    break;
                }
                jcb jcbVar = jcbVarArr[i];
                if (jcbVar != null && jcbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = jcbVarArr.length;
                jcb[] jcbVarArr2 = new jcb[length];
                jcbVarArr2[0] = jcbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    jcbVarArr2[i2] = jcbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return jcbVarArr2;
            }
        }
        return jcbVarArr;
    }

    @Override // mcb
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
