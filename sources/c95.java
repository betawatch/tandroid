// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class c95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbf b;

    public /* synthetic */ c95(nbf nbfVar, byte b) {
        this.a = b;
        this.b = nbfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new zu2(nbfVar, tLObject, tL_error, (byte) 1));
                break;
            case 1:
                nm.h3(new zu2(nbfVar, tLObject, tL_error, (byte) 3));
                break;
            default:
                nm.h3(new zu2(nbfVar, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
