// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class do6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ do6(to6 to6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = to6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        to6 to6Var = this.b;
        switch (b) {
            case 0:
                to6Var.g0(tLObject, tL_error);
                break;
            default:
                to6Var.getNotificationCenter().d(new do6(to6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
