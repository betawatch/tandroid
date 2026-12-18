// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hz6 implements lz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ew4 c;

    public /* synthetic */ hz6(Context context, ew4 ew4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = ew4Var;
    }

    @Override // lz6
    public final int a(Object obj) {
        byte b = this.a;
        ew4 ew4Var = this.c;
        Context context = this.b;
        dz6 dz6Var = (dz6) obj;
        switch (b) {
            case 0:
                String str = dz6Var.b;
                return ((str.equals(ew4Var.t) || str.equals(mz6.c(ew4Var))) && dz6Var.c(context, ew4Var, false) && dz6Var.d(ew4Var)) ? 1 : 0;
            default:
                return dz6Var.e(context, ew4Var) ? 1 : 0;
        }
    }
}
