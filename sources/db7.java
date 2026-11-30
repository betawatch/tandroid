// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class db7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ db7(ef7 ef7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.D(j, tL_error.text);
                lq7.f(ef7Var.currentAccount).k(lq7.H5, Long.valueOf(j));
                break;
            default:
                ef7Var.D(j, tL_error.text);
                ef7Var.l1.remove(Long.valueOf(j));
                break;
        }
    }
}
