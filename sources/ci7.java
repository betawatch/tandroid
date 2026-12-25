// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ci7(mi7 mi7Var, Context context, byte b) {
        this.a = b;
        this.b = mi7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        mi7 mi7Var = this.b;
        switch (b) {
            case 0:
                mi7Var.g0.a(false);
                cn.g3(new ci7(mi7Var, context, (byte) 1));
                break;
            default:
                if (cn.G1(context)) {
                    new a19(43, mi7Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
