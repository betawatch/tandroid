// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cz3 extends abb {
    public final /* synthetic */ boolean I3;
    public final /* synthetic */ dz3 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz3(dz3 dz3Var, Context context, int i, ewb ewbVar, boolean z) {
        super(i, ewbVar, context);
        this.J3 = dz3Var;
        this.I3 = z;
    }

    @Override // abb
    public final xab[] L1(xab[] xabVarArr) {
        if (xabVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i >= xabVarArr.length) {
                    i = -1;
                    break;
                }
                xab xabVar = xabVarArr[i];
                if (xabVar != null && xabVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = xabVarArr.length;
                xab[] xabVarArr2 = new xab[length];
                xabVarArr2[0] = xabVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    xabVarArr2[i2] = xabVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return xabVarArr2;
            }
        }
        return xabVarArr;
    }

    @Override // abb
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
