// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee0 implements he0 {
    public final /* synthetic */ ie0 a;
    public final /* synthetic */ kyd[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ lu5[] d;

    public /* synthetic */ ee0(ie0 ie0Var, kyd[] kydVarArr, Runnable[] runnableArr, lu5[] lu5VarArr) {
        this.a = ie0Var;
        this.b = kydVarArr;
        this.c = runnableArr;
        this.d = lu5VarArr;
    }

    @Override // he0
    public final void dispose() {
        ie0 ie0Var = this.a;
        kyd[] kydVarArr = this.b;
        Runnable[] runnableArr = this.c;
        lu5[] lu5VarArr = this.d;
        kydVarArr[0] = null;
        if (ie0Var.e.contains(runnableArr)) {
            zp3 zp3Var = Utilities.e;
            zp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                zp3Var.a(runnable);
            }
            ie0Var.e.remove(runnableArr);
        }
        for (lu5 lu5Var : lu5VarArr) {
            Bitmap bitmap = (Bitmap) ie0Var.b.remove(lu5Var);
            ie0Var.c.remove(lu5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
