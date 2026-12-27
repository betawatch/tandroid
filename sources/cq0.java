// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ ege c;

    public /* synthetic */ cq0(ege egeVar, ege egeVar2, byte b) {
        this.a = b;
        this.b = egeVar;
        this.c = egeVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                an.h3(new t47(tL_error, this.b, this.c));
                break;
            default:
                an.h3(new ol7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
