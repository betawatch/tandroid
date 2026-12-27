// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class k07 implements o07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cx4 c;

    public /* synthetic */ k07(Context context, cx4 cx4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = cx4Var;
    }

    @Override // o07
    public final int a(Object obj) {
        byte b = this.a;
        cx4 cx4Var = this.c;
        Context context = this.b;
        g07 g07Var = (g07) obj;
        switch (b) {
            case 0:
                String str = g07Var.b;
                return ((str.equals(cx4Var.t) || str.equals(p07.c(cx4Var))) && g07Var.c(context, cx4Var, false) && g07Var.d(cx4Var)) ? 1 : 0;
            default:
                return g07Var.e(context, cx4Var) ? 1 : 0;
        }
    }
}
