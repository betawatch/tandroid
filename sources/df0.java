// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df0 implements gf0 {
    public final /* synthetic */ hf0 a;
    public final /* synthetic */ v3e[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ xx5[] d;

    public /* synthetic */ df0(hf0 hf0Var, v3e[] v3eVarArr, Runnable[] runnableArr, xx5[] xx5VarArr) {
        this.a = hf0Var;
        this.b = v3eVarArr;
        this.c = runnableArr;
        this.d = xx5VarArr;
    }

    @Override // gf0
    public final void dispose() {
        hf0 hf0Var = this.a;
        v3e[] v3eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        xx5[] xx5VarArr = this.d;
        v3eVarArr[0] = null;
        if (hf0Var.e.contains(runnableArr)) {
            tr3 tr3Var = Utilities.e;
            tr3Var.getClass();
            for (Runnable runnable : runnableArr) {
                tr3Var.a(runnable);
            }
            hf0Var.e.remove(runnableArr);
        }
        for (xx5 xx5Var : xx5VarArr) {
            Bitmap bitmap = (Bitmap) hf0Var.b.remove(xx5Var);
            hf0Var.c.remove(xx5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
