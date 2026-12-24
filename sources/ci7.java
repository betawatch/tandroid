// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class ci7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ ci7(bk7 bk7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = bk7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        bk7 bk7Var = this.b;
        switch (b) {
            case 0:
                bk7Var.b(tL_error);
                break;
            default:
                bk7Var.b(tL_error);
                break;
        }
    }
}
