// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pmd implements ts2, gv3 {
    @Override // gv3
    public final zd0 a(Context context, String str, fv3 fv3Var) {
        zd0 zd0Var = new zd0();
        int a = fv3Var.a(context, str, true);
        zd0Var.b = a;
        if (a != 0) {
            zd0Var.c = 1;
            return zd0Var;
        }
        int b = fv3Var.b(context, str);
        zd0Var.a = b;
        if (b != 0) {
            zd0Var.c = -1;
        }
        return zd0Var;
    }

    @Override // ts2
    public final Object e0(ao2 ao2Var) {
        return new z74(ao2Var.c(om7.class));
    }
}
