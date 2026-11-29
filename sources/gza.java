// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gza implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e0b b;

    public /* synthetic */ gza(e0b e0bVar, byte b) {
        this.a = b;
        this.b = e0bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        e0b e0bVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new jya(e0bVar, tLObject, (byte) 1));
                break;
            case 1:
                hm.c3(new jya(e0bVar, tLObject, (byte) 2));
                break;
            case 2:
                hm.c3(new jya(e0bVar, tLObject, (byte) 3));
                break;
            case 3:
                hm.c3(new jya(e0bVar, tLObject, (byte) 4));
                break;
            default:
                hm.c3(new jya(e0bVar, tLObject, (byte) 0));
                break;
        }
    }
}
