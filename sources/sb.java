// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec b;
    public final /* synthetic */ ce c;

    public /* synthetic */ sb(ec ecVar, ce ceVar, byte b) {
        this.a = b;
        this.b = ecVar;
        this.c = ceVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ec ecVar = this.b;
                ecVar.getClass();
                final byte b = 1;
                final ce ceVar = this.c;
                am.f3(new Runnable() { // from class: tb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ce ceVar2 = ceVar;
                        ec ecVar2 = ecVar;
                        switch (b2) {
                            case 0:
                                ecVar2.G0(ceVar2, tLObject2, tL_error2);
                                break;
                            default:
                                ecVar2.J0(ceVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final ec ecVar2 = this.b;
                final ce ceVar2 = this.c;
                am.f3(new Runnable() { // from class: tb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ce ceVar22 = ceVar2;
                        ec ecVar22 = ecVar2;
                        switch (b22) {
                            case 0:
                                ecVar22.G0(ceVar22, tLObject2, tL_error2);
                                break;
                            default:
                                ecVar22.J0(ceVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
