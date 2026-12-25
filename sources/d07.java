// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class d07 implements h07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ gx4 c;

    public /* synthetic */ d07(Context context, gx4 gx4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = gx4Var;
    }

    @Override // h07
    public final int a(Object obj) {
        byte b = this.a;
        gx4 gx4Var = this.c;
        Context context = this.b;
        zz6 zz6Var = (zz6) obj;
        switch (b) {
            case 0:
                String str = zz6Var.b;
                return ((str.equals(gx4Var.t) || str.equals(i07.c(gx4Var))) && zz6Var.c(context, gx4Var, false) && zz6Var.d(gx4Var)) ? 1 : 0;
            default:
                return zz6Var.e(context, gx4Var) ? 1 : 0;
        }
    }
}
