// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ec7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ ec7(fg7 fg7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.D(j, tL_error.text);
                or7.f(fg7Var.currentAccount).k(or7.H5, Long.valueOf(j));
                break;
            default:
                fg7Var.D(j, tL_error.text);
                fg7Var.l1.remove(Long.valueOf(j));
                break;
        }
    }
}
