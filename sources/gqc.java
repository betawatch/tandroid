// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gqc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ gqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final mqc mqcVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() { // from class: jqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mqc mqcVar2 = mqcVar;
                        switch (b4) {
                            case 0:
                                mqcVar2.q0(tLObject2, tL_error2);
                                break;
                            default:
                                mqcVar2.r0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                cm.f3(new iqc(mqcVar, tL_error, b3));
                break;
            case 2:
                cm.f3(new iqc(mqcVar, tL_error, b2));
                break;
            case 3:
                cm.f3(new iqc(mqcVar, tL_error, (byte) 3));
                break;
            default:
                mqcVar.getClass();
                cm.f3(new Runnable() { // from class: jqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mqc mqcVar2 = mqcVar;
                        switch (b4) {
                            case 0:
                                mqcVar2.q0(tLObject2, tL_error2);
                                break;
                            default:
                                mqcVar2.r0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
