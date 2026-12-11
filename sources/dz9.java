// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dz9 extends we3 {
    @Override // we3
    public final void a(Context context, int i, f50 f50Var, Handler handler, v84 v84Var, ArrayList arrayList) {
        arrayList.add(new cz9(context, this.b, handler, v84Var, f50Var));
    }

    @Override // we3
    public final void c(Context context, int i, Handler handler, v84 v84Var, ArrayList arrayList) {
        us6 us6Var = new us6(context);
        us6Var.c = this.b;
        us6Var.d = (short) 5000;
        us6Var.e = handler;
        us6Var.f = v84Var;
        us6Var.g = (byte) 50;
        arrayList.add(new ez9(us6Var));
    }
}
