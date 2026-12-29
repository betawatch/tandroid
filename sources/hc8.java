// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ hc8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final m mVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: qc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b3) {
                            case 0:
                                mVar2.y0(tLObject2);
                                break;
                            default:
                                mVar2.A0(tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new nc8(mVar, tL_error, tLObject, b2));
                break;
            case 2:
                nm.h3(new oc8(mVar, tL_error, (byte) 0));
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: qc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b32) {
                            case 0:
                                mVar2.y0(tLObject2);
                                break;
                            default:
                                mVar2.A0(tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
