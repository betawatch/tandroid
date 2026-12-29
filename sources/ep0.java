// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ ubf c;

    public /* synthetic */ ep0(ubf ubfVar, ubf ubfVar2, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = ubfVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new qz6(tL_error, this.b, this.c));
                break;
            default:
                nm.h3(new jg7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
