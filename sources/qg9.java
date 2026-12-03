// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ c41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ stb e;

    public /* synthetic */ qg9(Runnable runnable, c41 c41Var, Context context, stb stbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = c41Var;
        this.d = context;
        this.e = stbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        stb stbVar = this.e;
        Context context = this.d;
        c41 c41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                c41Var.c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 10), stbVar)).j();
                break;
            case 1:
                runnable.run();
                c41Var.c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 12), stbVar)).j();
                break;
            default:
                runnable.run();
                c41Var.c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 13), stbVar)).j();
                break;
        }
    }
}
