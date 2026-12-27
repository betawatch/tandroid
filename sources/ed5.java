// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ed5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhe b;

    public /* synthetic */ ed5(jhe jheVar, byte b) {
        this.a = b;
        this.b = jheVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                an.h3(new rx2(jheVar, tLObject, tL_error, (byte) 1));
                break;
            case 1:
                an.h3(new rx2(jheVar, tLObject, tL_error, (byte) 3));
                break;
            default:
                an.h3(new rx2(jheVar, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
