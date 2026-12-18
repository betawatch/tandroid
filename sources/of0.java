// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of0 implements rf0 {
    public final /* synthetic */ sf0 a;
    public final /* synthetic */ nee[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ a36[] d;

    public /* synthetic */ of0(sf0 sf0Var, nee[] neeVarArr, Runnable[] runnableArr, a36[] a36VarArr) {
        this.a = sf0Var;
        this.b = neeVarArr;
        this.c = runnableArr;
        this.d = a36VarArr;
    }

    @Override // rf0
    public final void dispose() {
        sf0 sf0Var = this.a;
        nee[] neeVarArr = this.b;
        Runnable[] runnableArr = this.c;
        a36[] a36VarArr = this.d;
        neeVarArr[0] = null;
        if (sf0Var.e.contains(runnableArr)) {
            iu3 iu3Var = Utilities.e;
            iu3Var.getClass();
            for (Runnable runnable : runnableArr) {
                iu3Var.a(runnable);
            }
            sf0Var.e.remove(runnableArr);
        }
        for (a36 a36Var : a36VarArr) {
            Bitmap bitmap = (Bitmap) sf0Var.b.remove(a36Var);
            sf0Var.c.remove(a36Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
