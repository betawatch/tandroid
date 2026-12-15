// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ghc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mhc b;

    public /* synthetic */ ghc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final mhc mhcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: jhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mhc mhcVar2 = mhcVar;
                        switch (b4) {
                            case 0:
                                mhcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                mhcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new ihc(mhcVar, tL_error, b3));
                break;
            case 2:
                bm.f3(new ihc(mhcVar, tL_error, b2));
                break;
            case 3:
                bm.f3(new ihc(mhcVar, tL_error, (byte) 3));
                break;
            default:
                mhcVar.getClass();
                bm.f3(new Runnable() { // from class: jhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mhc mhcVar2 = mhcVar;
                        switch (b4) {
                            case 0:
                                mhcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                mhcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
