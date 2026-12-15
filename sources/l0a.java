// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l0a extends kf3 {
    @Override // kf3
    public final void a(Context context, int i, g50 g50Var, Handler handler, l94 l94Var, ArrayList arrayList) {
        arrayList.add(new k0a(context, this.b, handler, l94Var, g50Var));
    }

    @Override // kf3
    public final void c(Context context, int i, Handler handler, l94 l94Var, ArrayList arrayList) {
        rt6 rt6Var = new rt6(context);
        rt6Var.c = this.b;
        rt6Var.d = (short) 5000;
        rt6Var.e = handler;
        rt6Var.f = l94Var;
        rt6Var.g = (byte) 50;
        arrayList.add(new m0a(rt6Var));
    }
}
