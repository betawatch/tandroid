// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m1a extends if3 {
    @Override // if3
    public final void c(Context context, int i, a60 a60Var, Handler handler, z94 z94Var, ArrayList arrayList) {
        arrayList.add(new l1a(context, this.b, handler, z94Var, a60Var));
    }

    @Override // if3
    public final void e(Context context, int i, Handler handler, z94 z94Var, ArrayList arrayList) {
        bv6 bv6Var = new bv6(context);
        bv6Var.c = this.b;
        bv6Var.d = (short) 5000;
        bv6Var.e = handler;
        bv6Var.f = z94Var;
        bv6Var.g = (byte) 50;
        arrayList.add(new n1a(bv6Var));
    }
}
