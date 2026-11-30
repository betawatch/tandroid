// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ax3 extends i5b {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ bx3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax3(bx3 bx3Var, Context context, int i, kqb kqbVar, boolean z) {
        super(i, kqbVar, context);
        this.I3 = bx3Var;
        this.H3 = z;
    }

    @Override // i5b
    public final f5b[] H1(f5b[] f5bVarArr) {
        if (f5bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= f5bVarArr.length) {
                    i = -1;
                    break;
                }
                f5b f5bVar = f5bVarArr[i];
                if (f5bVar != null && f5bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = f5bVarArr.length;
                f5b[] f5bVarArr2 = new f5b[length];
                f5bVarArr2[0] = f5bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    f5bVarArr2[i2] = f5bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return f5bVarArr2;
            }
        }
        return f5bVarArr;
    }

    @Override // i5b
    public final void K1(int i) {
        super.K1(i);
        this.I3.d(false);
    }
}
