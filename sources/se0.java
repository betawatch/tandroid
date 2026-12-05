// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se0 implements ve0 {
    public final /* synthetic */ we0 a;
    public final /* synthetic */ z0e[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ pv5[] d;

    public /* synthetic */ se0(we0 we0Var, z0e[] z0eVarArr, Runnable[] runnableArr, pv5[] pv5VarArr) {
        this.a = we0Var;
        this.b = z0eVarArr;
        this.c = runnableArr;
        this.d = pv5VarArr;
    }

    @Override // ve0
    public final void dispose() {
        we0 we0Var = this.a;
        z0e[] z0eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        pv5[] pv5VarArr = this.d;
        z0eVarArr[0] = null;
        if (we0Var.e.contains(runnableArr)) {
            vq3 vq3Var = Utilities.e;
            vq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                vq3Var.a(runnable);
            }
            we0Var.e.remove(runnableArr);
        }
        for (pv5 pv5Var : pv5VarArr) {
            Bitmap bitmap = (Bitmap) we0Var.b.remove(pv5Var);
            we0Var.c.remove(pv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
