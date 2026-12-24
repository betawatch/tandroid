// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og0 implements rg0 {
    public final /* synthetic */ sg0 a;
    public final /* synthetic */ dhe[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ h46[] d;

    public /* synthetic */ og0(sg0 sg0Var, dhe[] dheVarArr, Runnable[] runnableArr, h46[] h46VarArr) {
        this.a = sg0Var;
        this.b = dheVarArr;
        this.c = runnableArr;
        this.d = h46VarArr;
    }

    @Override // rg0
    public final void dispose() {
        sg0 sg0Var = this.a;
        dhe[] dheVarArr = this.b;
        Runnable[] runnableArr = this.c;
        h46[] h46VarArr = this.d;
        dheVarArr[0] = null;
        if (sg0Var.e.contains(runnableArr)) {
            pv3 pv3Var = Utilities.e;
            pv3Var.getClass();
            for (Runnable runnable : runnableArr) {
                pv3Var.a(runnable);
            }
            sg0Var.e.remove(runnableArr);
        }
        for (h46 h46Var : h46VarArr) {
            Bitmap bitmap = (Bitmap) sg0Var.b.remove(h46Var);
            sg0Var.c.remove(h46Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
