// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qo6 implements uo6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wo4 c;

    public /* synthetic */ qo6(Context context, wo4 wo4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = wo4Var;
    }

    @Override // uo6
    public final int a(Object obj) {
        byte b = this.a;
        wo4 wo4Var = this.c;
        Context context = this.b;
        mo6 mo6Var = (mo6) obj;
        switch (b) {
            case 0:
                String str = mo6Var.b;
                return ((str.equals(wo4Var.t) || str.equals(vo6.c(wo4Var))) && mo6Var.c(context, wo4Var, false) && mo6Var.d(wo4Var)) ? 1 : 0;
            default:
                return mo6Var.e(context, wo4Var) ? 1 : 0;
        }
    }
}
