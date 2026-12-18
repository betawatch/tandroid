// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a8a extends gh3 {
    @Override // gh3
    public final void c(Context context, int i, r50 r50Var, Handler handler, pc4 pc4Var, ArrayList arrayList) {
        arrayList.add(new z7a(context, this.b, handler, pc4Var, r50Var));
    }

    @Override // gh3
    public final void e(Context context, int i, Handler handler, pc4 pc4Var, ArrayList arrayList) {
        pz6 pz6Var = new pz6(context);
        pz6Var.c = this.b;
        pz6Var.d = (short) 5000;
        pz6Var.e = handler;
        pz6Var.f = pc4Var;
        pz6Var.g = (byte) 50;
        arrayList.add(new b8a(pz6Var));
    }
}
