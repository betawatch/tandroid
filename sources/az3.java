// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class az3 extends jab {
    public final /* synthetic */ boolean I3;
    public final /* synthetic */ bz3 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az3(bz3 bz3Var, Context context, int i, nvb nvbVar, boolean z) {
        super(i, nvbVar, context);
        this.J3 = bz3Var;
        this.I3 = z;
    }

    @Override // jab
    public final gab[] L1(gab[] gabVarArr) {
        if (gabVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i >= gabVarArr.length) {
                    i = -1;
                    break;
                }
                gab gabVar = gabVarArr[i];
                if (gabVar != null && gabVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = gabVarArr.length;
                gab[] gabVarArr2 = new gab[length];
                gabVarArr2[0] = gabVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    gabVarArr2[i2] = gabVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return gabVarArr2;
            }
        }
        return gabVarArr;
    }

    @Override // jab
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
