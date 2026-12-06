// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class kf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ kf7(ch7 ch7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ch7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ch7 ch7Var = this.b;
        switch (b) {
            case 0:
                ch7Var.b(tL_error);
                break;
            default:
                ch7Var.b(tL_error);
                break;
        }
    }
}
