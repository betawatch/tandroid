// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ sd7(kh7 kh7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.D(j, tL_error.text);
                rt7.f(kh7Var.currentAccount).k(rt7.J5, Long.valueOf(j));
                break;
            default:
                kh7Var.D(j, tL_error.text);
                kh7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
