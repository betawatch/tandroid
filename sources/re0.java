// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re0 implements ue0 {
    public final /* synthetic */ ve0 a;
    public final /* synthetic */ jzd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ fv5[] d;

    public /* synthetic */ re0(ve0 ve0Var, jzd[] jzdVarArr, Runnable[] runnableArr, fv5[] fv5VarArr) {
        this.a = ve0Var;
        this.b = jzdVarArr;
        this.c = runnableArr;
        this.d = fv5VarArr;
    }

    @Override // ue0
    public final void dispose() {
        ve0 ve0Var = this.a;
        jzd[] jzdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        fv5[] fv5VarArr = this.d;
        jzdVarArr[0] = null;
        if (ve0Var.e.contains(runnableArr)) {
            uq3 uq3Var = Utilities.e;
            uq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                uq3Var.a(runnable);
            }
            ve0Var.e.remove(runnableArr);
        }
        for (fv5 fv5Var : fv5VarArr) {
            Bitmap bitmap = (Bitmap) ve0Var.b.remove(fv5Var);
            ve0Var.c.remove(fv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
