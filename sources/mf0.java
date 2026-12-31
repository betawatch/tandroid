// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf0 implements pf0 {
    public final /* synthetic */ qf0 a;
    public final /* synthetic */ p2h[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ cv5[] d;

    public /* synthetic */ mf0(qf0 qf0Var, p2h[] p2hVarArr, Runnable[] runnableArr, cv5[] cv5VarArr) {
        this.a = qf0Var;
        this.b = p2hVarArr;
        this.c = runnableArr;
        this.d = cv5VarArr;
    }

    @Override // pf0
    public final void dispose() {
        qf0 qf0Var = this.a;
        p2h[] p2hVarArr = this.b;
        Runnable[] runnableArr = this.c;
        cv5[] cv5VarArr = this.d;
        p2hVarArr[0] = null;
        if (qf0Var.e.contains(runnableArr)) {
            tq3 tq3Var = Utilities.e;
            tq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                tq3Var.a(runnable);
            }
            qf0Var.e.remove(runnableArr);
        }
        for (cv5 cv5Var : cv5VarArr) {
            Bitmap bitmap = (Bitmap) qf0Var.b.remove(cv5Var);
            qf0Var.c.remove(cv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
