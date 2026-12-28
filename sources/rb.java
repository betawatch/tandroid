// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc b;
    public final /* synthetic */ ze c;

    public /* synthetic */ rb(dc dcVar, ze zeVar, byte b) {
        this.a = b;
        this.b = dcVar;
        this.c = zeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final dc dcVar = this.b;
                dcVar.getClass();
                final byte b = 1;
                final ze zeVar = this.c;
                nm.h3(new Runnable() { // from class: sb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ze zeVar2 = zeVar;
                        dc dcVar2 = dcVar;
                        switch (b2) {
                            case 0:
                                dcVar2.N0(zeVar2, tLObject2, tL_error2);
                                break;
                            default:
                                dcVar2.Q0(zeVar2, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final dc dcVar2 = this.b;
                final ze zeVar2 = this.c;
                nm.h3(new Runnable() { // from class: sb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ze zeVar22 = zeVar2;
                        dc dcVar22 = dcVar2;
                        switch (b22) {
                            case 0:
                                dcVar22.N0(zeVar22, tLObject2, tL_error2);
                                break;
                            default:
                                dcVar22.Q0(zeVar22, tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
