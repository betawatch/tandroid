// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ nn6(do6 do6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = do6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        do6 do6Var = this.b;
        switch (b) {
            case 0:
                do6Var.g0(tLObject, tL_error);
                break;
            default:
                do6Var.getNotificationCenter().d(new nn6(do6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
