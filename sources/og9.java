// default package

import android.app.Activity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ u87 e;

    public /* synthetic */ og9(cw1 cw1Var, Activity activity, stb stbVar, u87 u87Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = activity;
        this.d = stbVar;
        this.e = u87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u87 u87Var = this.e;
        stb stbVar = this.d;
        Activity activity = this.c;
        cw1 cw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                c41.b0(cw1Var).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), stbVar)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                break;
            case 1:
                c41.b0(cw1Var).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new m9(activity, b2), stbVar)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                break;
            default:
                c41.b0(cw1Var).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), stbVar)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                break;
        }
    }
}
