// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf0 implements of0 {
    public final /* synthetic */ pf0 a;
    public final /* synthetic */ i2h[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ dt5[] d;

    public /* synthetic */ lf0(pf0 pf0Var, i2h[] i2hVarArr, Runnable[] runnableArr, dt5[] dt5VarArr) {
        this.a = pf0Var;
        this.b = i2hVarArr;
        this.c = runnableArr;
        this.d = dt5VarArr;
    }

    @Override // of0
    public final void dispose() {
        pf0 pf0Var = this.a;
        i2h[] i2hVarArr = this.b;
        Runnable[] runnableArr = this.c;
        dt5[] dt5VarArr = this.d;
        i2hVarArr[0] = null;
        if (pf0Var.e.contains(runnableArr)) {
            kp3 kp3Var = Utilities.e;
            kp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                kp3Var.a(runnable);
            }
            pf0Var.e.remove(runnableArr);
        }
        for (dt5 dt5Var : dt5VarArr) {
            Bitmap bitmap = (Bitmap) pf0Var.b.remove(dt5Var);
            pf0Var.c.remove(dt5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
