// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df0 implements gf0 {
    public final /* synthetic */ hf0 a;
    public final /* synthetic */ r3e[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ux5[] d;

    public /* synthetic */ df0(hf0 hf0Var, r3e[] r3eVarArr, Runnable[] runnableArr, ux5[] ux5VarArr) {
        this.a = hf0Var;
        this.b = r3eVarArr;
        this.c = runnableArr;
        this.d = ux5VarArr;
    }

    @Override // gf0
    public final void dispose() {
        hf0 hf0Var = this.a;
        r3e[] r3eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        ux5[] ux5VarArr = this.d;
        r3eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            sr3 sr3Var = Utilities.e;
            sr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                sr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (ux5 ux5Var : ux5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(ux5Var);
            hf0Var.c.remove(ux5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
