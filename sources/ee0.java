// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee0 implements he0 {
    public final /* synthetic */ ie0 a;
    public final /* synthetic */ jyd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ mu5[] d;

    public /* synthetic */ ee0(ie0 ie0Var, jyd[] jydVarArr, Runnable[] runnableArr, mu5[] mu5VarArr) {
        this.a = ie0Var;
        this.b = jydVarArr;
        this.c = runnableArr;
        this.d = mu5VarArr;
    }

    @Override // he0
    public final void dispose() {
        ie0 ie0Var = this.a;
        jyd[] jydVarArr = this.b;
        Runnable[] runnableArr = this.c;
        mu5[] mu5VarArr = this.d;
        jydVarArr[0] = null;
        if (ie0Var.e.contains(runnableArr)) {
            aq3 aq3Var = Utilities.e;
            aq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                aq3Var.a(runnable);
            }
            ie0Var.e.remove(runnableArr);
        }
        for (mu5 mu5Var : mu5VarArr) {
            Bitmap bitmap = (Bitmap) ie0Var.b.remove(mu5Var);
            ie0Var.c.remove(mu5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
