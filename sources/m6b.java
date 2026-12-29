// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7b b;

    public /* synthetic */ m6b(h7b h7bVar, byte b) {
        this.a = b;
        this.b = h7bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new m5b(h7bVar, tLObject, (byte) 1));
                break;
            case 1:
                nm.h3(new m5b(h7bVar, tLObject, (byte) 2));
                break;
            case 2:
                nm.h3(new m5b(h7bVar, tLObject, (byte) 3));
                break;
            case 3:
                nm.h3(new m5b(h7bVar, tLObject, (byte) 4));
                break;
            default:
                nm.h3(new m5b(h7bVar, tLObject, (byte) 0));
                break;
        }
    }
}
