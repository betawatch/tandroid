// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ fkc c;

    public /* synthetic */ fo0(fkc fkcVar, fkc fkcVar2, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = fkcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pl.e3(new lw6(tL_error, this.b, this.c));
                break;
            default:
                pl.e3(new ed7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
