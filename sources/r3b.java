// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4b b;

    public /* synthetic */ r3b(o4b o4bVar, byte b) {
        this.a = b;
        this.b = o4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 1));
                break;
            case 1:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 2));
                break;
            case 2:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 3));
                break;
            case 3:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 4));
                break;
            default:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 0));
                break;
        }
    }
}
