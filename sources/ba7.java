// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ba7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ ba7(ce7 ce7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.D(j, tL_error.text);
                ep7.f(ce7Var.currentAccount).k(ep7.H5, Long.valueOf(j));
                break;
            default:
                ce7Var.D(j, tL_error.text);
                ce7Var.l1.remove(Long.valueOf(j));
                break;
        }
    }
}
