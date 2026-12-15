// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ qmc c;

    public /* synthetic */ qo0(qmc qmcVar, qmc qmcVar2, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = qmcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new fy6(tL_error, this.b, this.c));
                break;
            default:
                bm.f3(new yf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
