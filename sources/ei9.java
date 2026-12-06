// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ nvb d;
    public final /* synthetic */ k97 e;

    public /* synthetic */ ei9(gw1 gw1Var, Activity activity, nvb nvbVar, k97 k97Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = nvbVar;
        this.e = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.e;
        nvb nvbVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                h41.b0(gw1Var).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 3), nvbVar)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                break;
            case 1:
                h41.b0(gw1Var).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new o9(activity, b2), nvbVar)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                break;
            default:
                h41.b0(gw1Var).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 4), nvbVar)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                break;
        }
    }
}
