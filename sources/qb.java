// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class qb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc b;
    public final /* synthetic */ pd c;

    public /* synthetic */ qb(cc ccVar, pd pdVar, byte b) {
        this.a = b;
        this.b = ccVar;
        this.c = pdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final cc ccVar = this.b;
                ccVar.getClass();
                final byte b = 1;
                final pd pdVar = this.c;
                ol.d3(new Runnable() { // from class: rb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pd pdVar2 = pdVar;
                        cc ccVar2 = ccVar;
                        switch (b2) {
                            case 0:
                                ccVar2.F0(pdVar2, tLObject2, tL_error2);
                                break;
                            default:
                                ccVar2.I0(pdVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final cc ccVar2 = this.b;
                final pd pdVar2 = this.c;
                ol.d3(new Runnable() { // from class: rb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pd pdVar22 = pdVar2;
                        cc ccVar22 = ccVar2;
                        switch (b22) {
                            case 0:
                                ccVar22.F0(pdVar22, tLObject2, tL_error2);
                                break;
                            default:
                                ccVar22.I0(pdVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
