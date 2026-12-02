// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re0 implements ue0 {
    public final /* synthetic */ ve0 a;
    public final /* synthetic */ kzd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ gv5[] d;

    public /* synthetic */ re0(ve0 ve0Var, kzd[] kzdVarArr, Runnable[] runnableArr, gv5[] gv5VarArr) {
        this.a = ve0Var;
        this.b = kzdVarArr;
        this.c = runnableArr;
        this.d = gv5VarArr;
    }

    @Override // ue0
    public final void dispose() {
        ve0 ve0Var = this.a;
        kzd[] kzdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        gv5[] gv5VarArr = this.d;
        kzdVarArr[0] = null;
        if (ve0Var.e.contains(runnableArr)) {
            uq3 uq3Var = Utilities.e;
            uq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                uq3Var.a(runnable);
            }
            ve0Var.e.remove(runnableArr);
        }
        for (gv5 gv5Var : gv5VarArr) {
            Bitmap bitmap = (Bitmap) ve0Var.b.remove(gv5Var);
            ve0Var.c.remove(gv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
