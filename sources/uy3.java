// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uy3 extends n8b {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ vy3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy3(vy3 vy3Var, Context context, int i, stb stbVar, boolean z) {
        super(i, stbVar, context);
        this.I3 = vy3Var;
        this.H3 = z;
    }

    @Override // n8b
    public final k8b[] L1(k8b[] k8bVarArr) {
        if (k8bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= k8bVarArr.length) {
                    i = -1;
                    break;
                }
                k8b k8bVar = k8bVarArr[i];
                if (k8bVar != null && k8bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = k8bVarArr.length;
                k8b[] k8bVarArr2 = new k8b[length];
                k8bVarArr2[0] = k8bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    k8bVarArr2[i2] = k8bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return k8bVarArr2;
            }
        }
        return k8bVarArr;
    }

    @Override // n8b
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
