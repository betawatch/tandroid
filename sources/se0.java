// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se0 implements ve0 {
    public final /* synthetic */ we0 a;
    public final /* synthetic */ jzd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ hv5[] d;

    public /* synthetic */ se0(we0 we0Var, jzd[] jzdVarArr, Runnable[] runnableArr, hv5[] hv5VarArr) {
        this.a = we0Var;
        this.b = jzdVarArr;
        this.c = runnableArr;
        this.d = hv5VarArr;
    }

    @Override // ve0
    public final void dispose() {
        we0 we0Var = this.a;
        jzd[] jzdVarArr = this.b;
        Runnable[] runnableArr = this.c;
        hv5[] hv5VarArr = this.d;
        jzdVarArr[0] = null;
        if (we0Var.e.contains(runnableArr)) {
            vq3 vq3Var = Utilities.e;
            vq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                vq3Var.a(runnable);
            }
            we0Var.e.remove(runnableArr);
        }
        for (hv5 hv5Var : hv5VarArr) {
            Bitmap bitmap = (Bitmap) we0Var.b.remove(hv5Var);
            we0Var.c.remove(hv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
