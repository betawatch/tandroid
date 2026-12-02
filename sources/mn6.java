// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ mn6(co6 co6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = co6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                co6Var.g0(tLObject, tL_error);
                break;
            default:
                co6Var.getNotificationCenter().d(new mn6(co6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
