// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j8a extends ai3 {
    @Override // ai3
    public final void c(Context context, int i, p60 p60Var, Handler handler, md4 md4Var, ArrayList arrayList) {
        arrayList.add(new i8a(context, this.b, handler, md4Var, p60Var));
    }

    @Override // ai3
    public final void e(Context context, int i, Handler handler, md4 md4Var, ArrayList arrayList) {
        e07 e07Var = new e07(context);
        e07Var.c = this.b;
        e07Var.d = (short) 5000;
        e07Var.e = handler;
        e07Var.f = md4Var;
        e07Var.g = (byte) 50;
        arrayList.add(new k8a(e07Var));
    }
}
