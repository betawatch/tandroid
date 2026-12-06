// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ h41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ nvb e;

    public /* synthetic */ gi9(Runnable runnable, h41 h41Var, Context context, nvb nvbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = h41Var;
        this.d = context;
        this.e = nvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nvb nvbVar = this.e;
        Context context = this.d;
        h41 h41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                h41Var.c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 10), nvbVar)).j();
                break;
            case 1:
                runnable.run();
                h41Var.c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 12), nvbVar)).j();
                break;
            default:
                runnable.run();
                h41Var.c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 13), nvbVar)).j();
                break;
        }
    }
}
