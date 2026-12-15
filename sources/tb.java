// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;
    public final /* synthetic */ de c;

    public /* synthetic */ tb(fc fcVar, de deVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = deVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final byte b = 1;
                final de deVar = this.c;
                bm.f3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        de deVar2 = deVar;
                        fc fcVar2 = fcVar;
                        switch (b2) {
                            case 0:
                                fcVar2.G0(deVar2, tLObject2, tL_error2);
                                break;
                            default:
                                fcVar2.J0(deVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final fc fcVar2 = this.b;
                final de deVar2 = this.c;
                bm.f3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        de deVar22 = deVar2;
                        fc fcVar22 = fcVar2;
                        switch (b22) {
                            case 0:
                                fcVar22.G0(deVar22, tLObject2, tL_error2);
                                break;
                            default:
                                fcVar22.J0(deVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
