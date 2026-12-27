// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;
    public final /* synthetic */ df c;

    public /* synthetic */ tb(fc fcVar, df dfVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = dfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final byte b = 1;
                final df dfVar = this.c;
                an.h3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        df dfVar2 = dfVar;
                        fc fcVar2 = fcVar;
                        switch (b2) {
                            case 0:
                                fcVar2.N0(dfVar2, tLObject2, tL_error2);
                                break;
                            default:
                                fcVar2.Q0(dfVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final fc fcVar2 = this.b;
                final df dfVar2 = this.c;
                an.h3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        df dfVar22 = dfVar2;
                        fc fcVar22 = fcVar2;
                        switch (b22) {
                            case 0:
                                fcVar22.N0(dfVar22, tLObject2, tL_error2);
                                break;
                            default:
                                fcVar22.Q0(dfVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
