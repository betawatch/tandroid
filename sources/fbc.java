// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fbc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbc b;

    public /* synthetic */ fbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final nbc nbcVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() { // from class: hbc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nbc nbcVar2 = nbcVar;
                        switch (b4) {
                            case 0:
                                nbcVar2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                nbcVar2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                hl.d3(new ibc(nbcVar, tL_error, b2));
                break;
            case 2:
                hl.d3(new ibc(nbcVar, tL_error, b3));
                break;
            case 3:
                hl.d3(new ibc(nbcVar, tL_error, (byte) 2));
                break;
            default:
                nbcVar.getClass();
                hl.d3(new Runnable() { // from class: hbc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nbc nbcVar2 = nbcVar;
                        switch (b4) {
                            case 0:
                                nbcVar2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                nbcVar2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
