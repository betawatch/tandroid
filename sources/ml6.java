// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ ml6(cm6 cm6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = cm6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                cm6Var.g0(tLObject, tL_error);
                break;
            default:
                cm6Var.getNotificationCenter().d(new ml6(cm6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
