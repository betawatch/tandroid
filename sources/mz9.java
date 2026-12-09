// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mz9 extends ye3 {
    @Override // ye3
    public final void a(Context context, int i, f50 f50Var, Handler handler, w84 w84Var, ArrayList arrayList) {
        arrayList.add(new lz9(context, this.b, handler, w84Var, f50Var));
    }

    @Override // ye3
    public final void c(Context context, int i, Handler handler, w84 w84Var, ArrayList arrayList) {
        vs6 vs6Var = new vs6(context);
        vs6Var.c = this.b;
        vs6Var.d = (short) 5000;
        vs6Var.e = handler;
        vs6Var.f = w84Var;
        vs6Var.g = (byte) 50;
        arrayList.add(new nz9(vs6Var));
    }
}
