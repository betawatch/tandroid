// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tu6 implements xu6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ et4 c;

    public /* synthetic */ tu6(Context context, et4 et4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = et4Var;
    }

    @Override // xu6
    public final int a(Object obj) {
        byte b = this.a;
        et4 et4Var = this.c;
        Context context = this.b;
        pu6 pu6Var = (pu6) obj;
        switch (b) {
            case 0:
                String str = pu6Var.b;
                return ((str.equals(et4Var.t) || str.equals(yu6.c(et4Var))) && pu6Var.c(context, et4Var, false) && pu6Var.d(et4Var)) ? 1 : 0;
            default:
                return pu6Var.e(context, et4Var) ? 1 : 0;
        }
    }
}
