// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ qf7(lj7 lj7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.D(j, tL_error.text);
                rv7.f(lj7Var.currentAccount).k(rv7.J5, Long.valueOf(j));
                break;
            default:
                lj7Var.D(j, tL_error.text);
                lj7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
