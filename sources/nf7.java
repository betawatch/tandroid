// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class nf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ nf7(ij7 ij7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.D(j, tL_error.text);
                ov7.f(ij7Var.currentAccount).k(ov7.J5, Long.valueOf(j));
                break;
            default:
                ij7Var.D(j, tL_error.text);
                ij7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
