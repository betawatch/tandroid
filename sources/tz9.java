// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tz9 extends hf3 {
    @Override // hf3
    public final void c(Context context, int i, a60 a60Var, Handler handler, y94 y94Var, ArrayList arrayList) {
        arrayList.add(new sz9(context, this.b, handler, y94Var, a60Var));
    }

    @Override // hf3
    public final void e(Context context, int i, Handler handler, y94 y94Var, ArrayList arrayList) {
        ut6 ut6Var = new ut6(context);
        ut6Var.c = this.b;
        ut6Var.d = (short) 5000;
        ut6Var.e = handler;
        ut6Var.f = y94Var;
        ut6Var.g = (byte) 50;
        arrayList.add(new uz9(ut6Var));
    }
}
