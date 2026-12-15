// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class o0a extends kf3 {
    @Override // kf3
    public final void a(Context context, int i, g50 g50Var, Handler handler, m94 m94Var, ArrayList arrayList) {
        arrayList.add(new n0a(context, this.b, handler, m94Var, g50Var));
    }

    @Override // kf3
    public final void c(Context context, int i, Handler handler, m94 m94Var, ArrayList arrayList) {
        ut6 ut6Var = new ut6(context);
        ut6Var.c = this.b;
        ut6Var.d = (short) 5000;
        ut6Var.e = handler;
        ut6Var.f = m94Var;
        ut6Var.g = (byte) 50;
        arrayList.add(new p0a(ut6Var));
    }
}
