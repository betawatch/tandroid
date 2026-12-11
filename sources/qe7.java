// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class qe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ qe7(li7 li7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.D(j, tL_error.text);
                ru7.f(li7Var.currentAccount).k(ru7.J5, Long.valueOf(j));
                break;
            default:
                li7Var.D(j, tL_error.text);
                li7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
