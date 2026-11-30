// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u38 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ u38(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final p pVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: c48
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b3) {
                            case 0:
                                pVar2.o0(tLObject2);
                                break;
                            default:
                                pVar2.q0(tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                gl.d3(new a48(pVar, tL_error, tLObject, b2));
                break;
            case 2:
                gl.d3(new an7(pVar, tL_error, (byte) 29));
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: c48
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b32) {
                            case 0:
                                pVar2.o0(tLObject2);
                                break;
                            default:
                                pVar2.q0(tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
