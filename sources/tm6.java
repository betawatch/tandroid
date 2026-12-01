// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ tm6(jn6 jn6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jn6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                jn6Var.f0(tLObject, tL_error);
                break;
            default:
                jn6Var.getNotificationCenter().d(new tm6(jn6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
