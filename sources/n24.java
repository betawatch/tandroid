// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n24 extends lkb {
    public final /* synthetic */ boolean L3;
    public final /* synthetic */ o24 M3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n24(o24 o24Var, Context context, int i, f6c f6cVar, boolean z) {
        super(i, f6cVar, context);
        this.M3 = o24Var;
        this.L3 = z;
    }

    @Override // lkb
    public final ikb[] L1(ikb[] ikbVarArr) {
        if (ikbVarArr != null && this.L3) {
            int i = 0;
            while (true) {
                if (i >= ikbVarArr.length) {
                    i = -1;
                    break;
                }
                ikb ikbVar = ikbVarArr[i];
                if (ikbVar != null && ikbVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = ikbVarArr.length;
                ikb[] ikbVarArr2 = new ikb[length];
                ikbVarArr2[0] = ikbVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    ikbVarArr2[i2] = ikbVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return ikbVarArr2;
            }
        }
        return ikbVarArr;
    }

    @Override // lkb
    public final void O1(int i) {
        super.O1(i);
        this.M3.d(false);
    }
}
