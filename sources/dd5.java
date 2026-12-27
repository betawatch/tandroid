// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dd5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfe b;

    public /* synthetic */ dd5(xfe xfeVar, byte b) {
        this.a = b;
        this.b = xfeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xfe xfeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new qx2(xfeVar, tLObject, tL_error, (byte) 1));
                break;
            case 1:
                an.h3(new qx2(xfeVar, tLObject, tL_error, (byte) 3));
                break;
            default:
                an.h3(new qx2(xfeVar, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
