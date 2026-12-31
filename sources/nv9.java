// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nv9 extends qd3 {
    @Override // qd3
    public final void c(Context context, int i, v50 v50Var, Handler handler, y74 y74Var, ArrayList arrayList) {
        arrayList.add(new mv9(context, this.b, handler, y74Var, v50Var));
    }

    @Override // qd3
    public final void e(Context context, int i, Handler handler, y74 y74Var, ArrayList arrayList) {
        er6 er6Var = new er6(context);
        er6Var.c = this.b;
        er6Var.d = (short) 5000;
        er6Var.e = handler;
        er6Var.f = y74Var;
        er6Var.g = (byte) 50;
        arrayList.add(new ov9(er6Var));
    }
}
