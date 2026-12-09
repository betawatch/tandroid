// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ez3 extends ebb {
    public final /* synthetic */ boolean I3;
    public final /* synthetic */ fz3 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez3(fz3 fz3Var, Context context, int i, iwb iwbVar, boolean z) {
        super(i, iwbVar, context);
        this.J3 = fz3Var;
        this.I3 = z;
    }

    @Override // ebb
    public final bbb[] L1(bbb[] bbbVarArr) {
        if (bbbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i >= bbbVarArr.length) {
                    i = -1;
                    break;
                }
                bbb bbbVar = bbbVarArr[i];
                if (bbbVar != null && bbbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = bbbVarArr.length;
                bbb[] bbbVarArr2 = new bbb[length];
                bbbVarArr2[0] = bbbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    bbbVarArr2[i2] = bbbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return bbbVarArr2;
            }
        }
        return bbbVarArr;
    }

    @Override // ebb
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
