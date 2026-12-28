// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n04 extends tab {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ o04 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n04(o04 o04Var, Context context, int i, wie wieVar, boolean z) {
        super(i, wieVar, context);
        this.L3 = o04Var;
        this.K3 = z;
    }

    @Override // tab
    public final qab[] N1(qab[] qabVarArr) {
        if (qabVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= qabVarArr.length) {
                    i = -1;
                    break;
                }
                qab qabVar = qabVarArr[i];
                if (qabVar != null && qabVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = qabVarArr.length;
                qab[] qabVarArr2 = new qab[length];
                qabVarArr2[0] = qabVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    qabVarArr2[i2] = qabVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return qabVarArr2;
            }
        }
        return qabVarArr;
    }

    @Override // tab
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
