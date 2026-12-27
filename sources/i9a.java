// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i9a extends bi3 {
    @Override // bi3
    public final void c(Context context, int i, p60 p60Var, Handler handler, nd4 nd4Var, ArrayList arrayList) {
        arrayList.add(new h9a(context, this.b, handler, nd4Var, p60Var));
    }

    @Override // bi3
    public final void e(Context context, int i, Handler handler, nd4 nd4Var, ArrayList arrayList) {
        s07 s07Var = new s07(context);
        s07Var.c = this.b;
        s07Var.d = (short) 5000;
        s07Var.e = handler;
        s07Var.f = nd4Var;
        s07Var.g = (byte) 50;
        arrayList.add(new j9a(s07Var));
    }
}
