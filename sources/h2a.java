// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class h2a extends gf3 {
    @Override // gf3
    public final void a(Context context, int i, g50 g50Var, Handler handler, j94 j94Var, ArrayList arrayList) {
        arrayList.add(new g2a(context, this.b, handler, j94Var, g50Var));
    }

    @Override // gf3
    public final void c(Context context, int i, Handler handler, j94 j94Var, ArrayList arrayList) {
        vu6 vu6Var = new vu6(context);
        vu6Var.c = this.b;
        vu6Var.d = (short) 5000;
        vu6Var.e = handler;
        vu6Var.f = j94Var;
        vu6Var.g = (byte) 50;
        arrayList.add(new i2a(vu6Var));
    }
}
