// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ay3 extends u7b {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ by3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay3(by3 by3Var, Context context, int i, atb atbVar, boolean z) {
        super(i, atbVar, context);
        this.I3 = by3Var;
        this.H3 = z;
    }

    @Override // u7b
    public final r7b[] K1(r7b[] r7bVarArr) {
        if (r7bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= r7bVarArr.length) {
                    i = -1;
                    break;
                }
                r7b r7bVar = r7bVarArr[i];
                if (r7bVar != null && r7bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = r7bVarArr.length;
                r7b[] r7bVarArr2 = new r7b[length];
                r7bVarArr2[0] = r7bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    r7bVarArr2[i2] = r7bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return r7bVarArr2;
            }
        }
        return r7bVarArr;
    }

    @Override // u7b
    public final void N1(int i) {
        super.N1(i);
        this.I3.d(false);
    }
}
