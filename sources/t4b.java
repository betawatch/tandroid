// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class t4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o5b b;

    public /* synthetic */ t4b(o5b o5bVar, byte b) {
        this.a = b;
        this.b = o5bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o5b o5bVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new t3b(o5bVar, tLObject, (byte) 1));
                break;
            case 1:
                nm.h3(new t3b(o5bVar, tLObject, (byte) 2));
                break;
            case 2:
                nm.h3(new t3b(o5bVar, tLObject, (byte) 3));
                break;
            case 3:
                nm.h3(new t3b(o5bVar, tLObject, (byte) 4));
                break;
            default:
                nm.h3(new t3b(o5bVar, tLObject, (byte) 0));
                break;
        }
    }
}
