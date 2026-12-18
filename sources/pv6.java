// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ pv6(fw6 fw6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = fw6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                fw6Var.n0(tLObject, tL_error);
                break;
            default:
                fw6Var.getNotificationCenter().d(new pv6(fw6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
