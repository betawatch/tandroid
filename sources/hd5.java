// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hd5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;

    public /* synthetic */ hd5(vwc vwcVar, byte b) {
        this.a = b;
        this.b = vwcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new cy2(vwcVar, tLObject, tL_error, (byte) 1));
                break;
            case 1:
                cn.g3(new cy2(vwcVar, tLObject, tL_error, (byte) 3));
                break;
            default:
                cn.g3(new cy2(vwcVar, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
