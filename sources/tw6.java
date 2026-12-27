// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ tw6(jx6 jx6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jx6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        jx6 jx6Var = this.b;
        switch (b) {
            case 0:
                jx6Var.o0(tLObject, tL_error);
                break;
            default:
                jx6Var.getNotificationCenter().d(new tw6(jx6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
