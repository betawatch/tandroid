// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud0 implements xd0 {
    public final /* synthetic */ yd0 a;
    public final /* synthetic */ hvd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ls5[] d;

    public /* synthetic */ ud0(yd0 yd0Var, hvd[] hvdVarArr, Runnable[] runnableArr, ls5[] ls5VarArr) {
        this.a = yd0Var;
        this.b = hvdVarArr;
        this.c = runnableArr;
        this.d = ls5VarArr;
    }

    @Override // xd0
    public final void dispose() {
        yd0 yd0Var = this.a;
        hvd[] hvdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        ls5[] ls5VarArr = this.d;
        hvdVarArr[0] = null;
        if (yd0Var.e.contains(runnableArr)) {
            dp3 dp3Var = Utilities.e;
            dp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                dp3Var.a(runnable);
            }
            yd0Var.e.remove(runnableArr);
        }
        for (ls5 ls5Var : ls5VarArr) {
            Bitmap bitmap = (Bitmap) yd0Var.b.remove(ls5Var);
            yd0Var.c.remove(ls5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
