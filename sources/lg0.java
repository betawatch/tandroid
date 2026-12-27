// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg0 implements og0 {
    public final /* synthetic */ pg0 a;
    public final /* synthetic */ zyf[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ x36[] d;

    public /* synthetic */ lg0(pg0 pg0Var, zyf[] zyfVarArr, Runnable[] runnableArr, x36[] x36VarArr) {
        this.a = pg0Var;
        this.b = zyfVarArr;
        this.c = runnableArr;
        this.d = x36VarArr;
    }

    @Override // og0
    public final void dispose() {
        pg0 pg0Var = this.a;
        zyf[] zyfVarArr = this.b;
        Runnable[] runnableArr = this.c;
        x36[] x36VarArr = this.d;
        zyfVarArr[0] = null;
        if (pg0Var.e.contains(runnableArr)) {
            iv3 iv3Var = Utilities.e;
            iv3Var.getClass();
            for (Runnable runnable : runnableArr) {
                iv3Var.a(runnable);
            }
            pg0Var.e.remove(runnableArr);
        }
        for (x36 x36Var : x36VarArr) {
            Bitmap bitmap = (Bitmap) pg0Var.b.remove(x36Var);
            pg0Var.c.remove(x36Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
