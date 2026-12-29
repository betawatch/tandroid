// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ lr6(sr6 sr6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = sr6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        sr6 sr6Var = this.b;
        switch (b) {
            case 0:
                sr6Var.getNotificationCenter().d(new lr6(sr6Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                sr6Var.o0(tLObject, tL_error);
                break;
        }
    }
}
