// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ rf7(mj7 mj7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.D(j, tL_error.text);
                sv7.f(mj7Var.currentAccount).k(sv7.J5, Long.valueOf(j));
                break;
            default:
                mj7Var.D(j, tL_error.text);
                mj7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
