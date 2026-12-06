// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ry9 extends te3 {
    @Override // te3
    public final void a(Context context, int i, a50 a50Var, Handler handler, s84 s84Var, ArrayList arrayList) {
        arrayList.add(new qy9(context, this.b, handler, s84Var, a50Var));
    }

    @Override // te3
    public final void c(Context context, int i, Handler handler, s84 s84Var, ArrayList arrayList) {
        qr6 qr6Var = new qr6(context);
        qr6Var.c = this.b;
        qr6Var.d = (short) 5000;
        qr6Var.e = handler;
        qr6Var.f = s84Var;
        qr6Var.g = (byte) 50;
        arrayList.add(new sy9(qr6Var));
    }
}
