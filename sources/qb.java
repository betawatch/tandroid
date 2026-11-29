// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc b;
    public final /* synthetic */ ie c;

    public /* synthetic */ qb(cc ccVar, ie ieVar, byte b) {
        this.a = b;
        this.b = ccVar;
        this.c = ieVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final cc ccVar = this.b;
                ccVar.getClass();
                final byte b = 1;
                final ie ieVar = this.c;
                hm.c3(new Runnable() { // from class: rb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ie ieVar2 = ieVar;
                        cc ccVar2 = ccVar;
                        switch (b2) {
                            case 0:
                                ccVar2.F0(ieVar2, tLObject2, tL_error2);
                                break;
                            default:
                                ccVar2.I0(ieVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final cc ccVar2 = this.b;
                final ie ieVar2 = this.c;
                hm.c3(new Runnable() { // from class: rb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ie ieVar22 = ieVar2;
                        cc ccVar22 = ccVar2;
                        switch (b22) {
                            case 0:
                                ccVar22.F0(ieVar22, tLObject2, tL_error2);
                                break;
                            default:
                                ccVar22.I0(ieVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
