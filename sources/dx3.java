// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dx3 extends o6b {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ ex3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx3(ex3 ex3Var, Context context, int i, trb trbVar, boolean z) {
        super(i, trbVar, context);
        this.I3 = ex3Var;
        this.H3 = z;
    }

    @Override // o6b
    public final l6b[] H1(l6b[] l6bVarArr) {
        if (l6bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= l6bVarArr.length) {
                    i = -1;
                    break;
                }
                l6b l6bVar = l6bVarArr[i];
                if (l6bVar != null && l6bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = l6bVarArr.length;
                l6b[] l6bVarArr2 = new l6b[length];
                l6bVarArr2[0] = l6bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    l6bVarArr2[i2] = l6bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return l6bVarArr2;
            }
        }
        return l6bVarArr;
    }

    @Override // o6b
    public final void K1(int i) {
        super.K1(i);
        this.I3.d(false);
    }
}
