// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m0a extends kf3 {
    @Override // kf3
    public final void a(Context context, int i, g50 g50Var, Handler handler, m94 m94Var, ArrayList arrayList) {
        arrayList.add(new l0a(context, this.b, handler, m94Var, g50Var));
    }

    @Override // kf3
    public final void c(Context context, int i, Handler handler, m94 m94Var, ArrayList arrayList) {
        st6 st6Var = new st6(context);
        st6Var.c = this.b;
        st6Var.d = (short) 5000;
        st6Var.e = handler;
        st6Var.f = m94Var;
        st6Var.g = (byte) 50;
        arrayList.add(new n0a(st6Var));
    }
}
