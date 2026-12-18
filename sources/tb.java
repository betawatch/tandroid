// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;
    public final /* synthetic */ ee c;

    public /* synthetic */ tb(fc fcVar, ee eeVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = eeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final byte b = 1;
                final ee eeVar = this.c;
                cm.f3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ee eeVar2 = eeVar;
                        fc fcVar2 = fcVar;
                        switch (b2) {
                            case 0:
                                fcVar2.N0(eeVar2, tLObject2, tL_error2);
                                break;
                            default:
                                fcVar2.Q0(eeVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final fc fcVar2 = this.b;
                final ee eeVar2 = this.c;
                cm.f3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ee eeVar22 = eeVar2;
                        fc fcVar22 = fcVar2;
                        switch (b22) {
                            case 0:
                                fcVar22.N0(eeVar22, tLObject2, tL_error2);
                                break;
                            default:
                                fcVar22.Q0(eeVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
