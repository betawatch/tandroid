// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ glc c;

    public /* synthetic */ po0(glc glcVar, glc glcVar2, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = glcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new wx6(tL_error, this.b, this.c));
                break;
            default:
                bm.f3(new nf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
