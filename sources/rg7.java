// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ rg7(mk7 mk7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.D(j, tL_error.text);
                ex7.f(mk7Var.currentAccount).k(ex7.N5, Long.valueOf(j));
                break;
            default:
                mk7Var.D(j, tL_error.text);
                mk7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
