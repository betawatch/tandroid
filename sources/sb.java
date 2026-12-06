// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class sb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec b;
    public final /* synthetic */ wd c;

    public /* synthetic */ sb(ec ecVar, wd wdVar, byte b) {
        this.a = b;
        this.b = ecVar;
        this.c = wdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ec ecVar = this.b;
                ecVar.getClass();
                final byte b = 1;
                final wd wdVar = this.c;
                ul.e3(new Runnable() { // from class: tb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        wd wdVar2 = wdVar;
                        ec ecVar2 = ecVar;
                        switch (b2) {
                            case 0:
                                ecVar2.F0(wdVar2, tLObject2, tL_error2);
                                break;
                            default:
                                ecVar2.I0(wdVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final ec ecVar2 = this.b;
                final wd wdVar2 = this.c;
                ul.e3(new Runnable() { // from class: tb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        wd wdVar22 = wdVar2;
                        ec ecVar22 = ecVar2;
                        switch (b22) {
                            case 0:
                                ecVar22.F0(wdVar22, tLObject2, tL_error2);
                                break;
                            default:
                                ecVar22.I0(wdVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
