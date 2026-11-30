// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gv9 extends ad3 {
    @Override // ad3
    public final void a(Context context, int i, x30 x30Var, Handler handler, y64 y64Var, ArrayList arrayList) {
        arrayList.add(new fv9(context, this.b, handler, y64Var, x30Var));
    }

    @Override // ad3
    public final void c(Context context, int i, Handler handler, y64 y64Var, ArrayList arrayList) {
        hp6 hp6Var = new hp6(context);
        hp6Var.c = this.b;
        hp6Var.d = (short) 5000;
        hp6Var.e = handler;
        hp6Var.f = y64Var;
        hp6Var.g = (byte) 50;
        arrayList.add(new hv9(hp6Var));
    }
}
