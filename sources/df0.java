// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df0 implements gf0 {
    public final /* synthetic */ hf0 a;
    public final /* synthetic */ z6e[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ iy5[] d;

    public /* synthetic */ df0(hf0 hf0Var, z6e[] z6eVarArr, Runnable[] runnableArr, iy5[] iy5VarArr) {
        this.a = hf0Var;
        this.b = z6eVarArr;
        this.c = runnableArr;
        this.d = iy5VarArr;
    }

    @Override // gf0
    public final void dispose() {
        hf0 hf0Var = this.a;
        z6e[] z6eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        iy5[] iy5VarArr = this.d;
        z6eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            wr3 wr3Var = Utilities.e;
            wr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                wr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (iy5 iy5Var : iy5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(iy5Var);
            hf0Var.c.remove(iy5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
