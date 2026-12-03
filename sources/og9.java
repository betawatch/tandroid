// default package

import android.app.Activity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class og9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ t87 e;

    public /* synthetic */ og9(bw1 bw1Var, Activity activity, stb stbVar, t87 t87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = activity;
        this.d = stbVar;
        this.e = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t87 t87Var = this.e;
        stb stbVar = this.d;
        Activity activity = this.c;
        bw1 bw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                b41.b0(bw1Var).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), stbVar)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                break;
            case 1:
                b41.b0(bw1Var).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new m9(activity, b2), stbVar)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                break;
            default:
                b41.b0(bw1Var).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), stbVar)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                break;
        }
    }
}
