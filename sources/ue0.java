// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue0 implements xe0 {
    public final /* synthetic */ ye0 a;
    public final /* synthetic */ vvd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ gt5[] d;

    public /* synthetic */ ue0(ye0 ye0Var, vvd[] vvdVarArr, Runnable[] runnableArr, gt5[] gt5VarArr) {
        this.a = ye0Var;
        this.b = vvdVarArr;
        this.c = runnableArr;
        this.d = gt5VarArr;
    }

    @Override // xe0
    public final void dispose() {
        ye0 ye0Var = this.a;
        vvd[] vvdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        gt5[] gt5VarArr = this.d;
        vvdVarArr[0] = null;
        if (ye0Var.e.contains(runnableArr)) {
            aq3 aq3Var = Utilities.e;
            aq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                aq3Var.a(runnable);
            }
            ye0Var.e.remove(runnableArr);
        }
        for (gt5 gt5Var : gt5VarArr) {
            Bitmap bitmap = (Bitmap) ye0Var.b.remove(gt5Var);
            ye0Var.c.remove(gt5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
