// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class jm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ jm7(cq7 cq7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.D(j, tL_error.text);
                v28.f(cq7Var.currentAccount).k(v28.N5, Long.valueOf(j));
                break;
            default:
                cq7Var.D(j, tL_error.text);
                cq7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
