// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ dq6(tq6 tq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = tq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        tq6 tq6Var = this.b;
        switch (b) {
            case 0:
                tq6Var.h0(tLObject, tL_error);
                break;
            default:
                tq6Var.getNotificationCenter().d(new dq6(tq6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
