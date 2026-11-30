// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud0 implements xd0 {
    public final /* synthetic */ yd0 a;
    public final /* synthetic */ gxd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ot5[] d;

    public /* synthetic */ ud0(yd0 yd0Var, gxd[] gxdVarArr, Runnable[] runnableArr, ot5[] ot5VarArr) {
        this.a = yd0Var;
        this.b = gxdVarArr;
        this.c = runnableArr;
        this.d = ot5VarArr;
    }

    @Override // xd0
    public final void dispose() {
        yd0 yd0Var = this.a;
        gxd[] gxdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        ot5[] ot5VarArr = this.d;
        gxdVarArr[0] = null;
        if (yd0Var.e.contains(runnableArr)) {
            gp3 gp3Var = Utilities.e;
            gp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                gp3Var.a(runnable);
            }
            yd0Var.e.remove(runnableArr);
        }
        for (ot5 ot5Var : ot5VarArr) {
            Bitmap bitmap = (Bitmap) yd0Var.b.remove(ot5Var);
            yd0Var.c.remove(ot5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
