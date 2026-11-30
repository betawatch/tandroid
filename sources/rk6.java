// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ rk6(hl6 hl6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = hl6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        hl6 hl6Var = this.b;
        switch (b) {
            case 0:
                hl6Var.e0(tLObject, tL_error);
                break;
            default:
                hl6Var.getNotificationCenter().d(new rk6(hl6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
