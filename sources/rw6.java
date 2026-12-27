// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ rw6(hx6 hx6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = hx6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        hx6 hx6Var = this.b;
        switch (b) {
            case 0:
                hx6Var.o0(tLObject, tL_error);
                break;
            default:
                hx6Var.getNotificationCenter().d(new rw6(hx6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
