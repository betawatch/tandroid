// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df0 implements gf0 {
    public final /* synthetic */ hf0 a;
    public final /* synthetic */ t3e[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ vx5[] d;

    public /* synthetic */ df0(hf0 hf0Var, t3e[] t3eVarArr, Runnable[] runnableArr, vx5[] vx5VarArr) {
        this.a = hf0Var;
        this.b = t3eVarArr;
        this.c = runnableArr;
        this.d = vx5VarArr;
    }

    @Override // gf0
    public final void dispose() {
        hf0 hf0Var = this.a;
        t3e[] t3eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        vx5[] vx5VarArr = this.d;
        t3eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            tr3 tr3Var = Utilities.e;
            tr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                tr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (vx5 vx5Var : vx5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(vx5Var);
            hf0Var.c.remove(vx5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
