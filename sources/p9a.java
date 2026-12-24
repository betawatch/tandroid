// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p9a extends ki3 {
    @Override // ki3
    public final void c(Context context, int i, r60 r60Var, Handler handler, ud4 ud4Var, ArrayList arrayList) {
        arrayList.add(new o9a(context, this.b, handler, ud4Var, r60Var));
    }

    @Override // ki3
    public final void e(Context context, int i, Handler handler, ud4 ud4Var, ArrayList arrayList) {
        a17 a17Var = new a17(context);
        a17Var.c = this.b;
        a17Var.d = (short) 5000;
        a17Var.e = handler;
        a17Var.f = ud4Var;
        a17Var.g = (byte) 50;
        arrayList.add(new q9a(a17Var));
    }
}
