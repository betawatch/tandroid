// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ qhe c;

    public /* synthetic */ cq0(qhe qheVar, qhe qheVar2, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = qheVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                an.h3(new h57(tL_error, this.b, this.c));
                break;
            default:
                an.h3(new dm7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
