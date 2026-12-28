// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class oj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ u41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ wie e;

    public /* synthetic */ oj9(Runnable runnable, u41 u41Var, Context context, wie wieVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = u41Var;
        this.d = context;
        this.e = wieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wie wieVar = this.e;
        Context context = this.d;
        u41 u41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                u41Var.c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 10), wieVar)).j();
                break;
            case 1:
                runnable.run();
                u41Var.c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 12), wieVar)).j();
                break;
            default:
                runnable.run();
                u41Var.c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 13), wieVar)).j();
                break;
        }
    }
}
