// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d7f implements dv2, jz3 {
    public /* synthetic */ d7f(Context context) {
    }

    @Override // jz3
    public final jf0 a(Context context, String str, iz3 iz3Var) {
        jf0 jf0Var = new jf0();
        int a = iz3Var.a(context, str, true);
        jf0Var.b = a;
        if (a != 0) {
            jf0Var.c = 1;
            return jf0Var;
        }
        int b = iz3Var.b(context, str);
        jf0Var.a = b;
        if (b != 0) {
            jf0Var.c = -1;
        }
        return jf0Var;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        return new kc4(iq2Var.c(pt7.class));
    }
}
