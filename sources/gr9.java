// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ d51 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ f6c e;

    public /* synthetic */ gr9(Runnable runnable, d51 d51Var, Context context, f6c f6cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = d51Var;
        this.d = context;
        this.e = f6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f6c f6cVar = this.e;
        Context context = this.d;
        d51 d51Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                d51Var.c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 10), f6cVar)).j();
                break;
            case 1:
                runnable.run();
                d51Var.c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 12), f6cVar)).j();
                break;
            default:
                runnable.run();
                d51Var.c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 13), f6cVar)).j();
                break;
        }
    }
}
