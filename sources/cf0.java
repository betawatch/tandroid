// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf0 implements ff0 {
    public final /* synthetic */ gf0 a;
    public final /* synthetic */ w1e[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ yw5[] d;

    public /* synthetic */ cf0(gf0 gf0Var, w1e[] w1eVarArr, Runnable[] runnableArr, yw5[] yw5VarArr) {
        this.a = gf0Var;
        this.b = w1eVarArr;
        this.c = runnableArr;
        this.d = yw5VarArr;
    }

    @Override // ff0
    public final void dispose() {
        gf0 gf0Var = this.a;
        w1e[] w1eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        yw5[] yw5VarArr = this.d;
        w1eVarArr[0] = null;
        if (gf0Var.e.contains(runnableArr)) {
            dr3 dr3Var = Utilities.e;
            dr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                dr3Var.a(runnable);
            }
            gf0Var.e.remove(runnableArr);
        }
        for (yw5 yw5Var : yw5VarArr) {
            Bitmap bitmap = (Bitmap) gf0Var.b.remove(yw5Var);
            gf0Var.c.remove(yw5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
