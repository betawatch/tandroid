// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class og0 implements rg0 {
    public final /* synthetic */ sg0 a;
    public final /* synthetic */ vfe[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ e46[] d;

    public /* synthetic */ og0(sg0 sg0Var, vfe[] vfeVarArr, Runnable[] runnableArr, e46[] e46VarArr) {
        this.a = sg0Var;
        this.b = vfeVarArr;
        this.c = runnableArr;
        this.d = e46VarArr;
    }

    @Override // rg0
    public final void dispose() {
        sg0 sg0Var = this.a;
        vfe[] vfeVarArr = this.b;
        Runnable[] runnableArr = this.c;
        e46[] e46VarArr = this.d;
        vfeVarArr[0] = null;
        if (sg0Var.e.contains(runnableArr)) {
            nv3 nv3Var = Utilities.e;
            nv3Var.getClass();
            for (Runnable runnable : runnableArr) {
                nv3Var.a(runnable);
            }
            sg0Var.e.remove(runnableArr);
        }
        for (e46 e46Var : e46VarArr) {
            Bitmap bitmap = (Bitmap) sg0Var.b.remove(e46Var);
            sg0Var.c.remove(e46Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
