// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu5 b;

    public /* synthetic */ ou5(qu5 qu5Var, byte b) {
        this.a = b;
        this.b = qu5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qu5 qu5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new gu5(qu5Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                hm.c3(new hi5(qu5Var, tL_error, (byte) 12));
                break;
        }
    }
}
