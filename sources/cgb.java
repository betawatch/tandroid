// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cgb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ygb b;

    public /* synthetic */ cgb(ygb ygbVar, byte b) {
        this.a = b;
        this.b = ygbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 1));
                break;
            case 1:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 2));
                break;
            case 2:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 3));
                break;
            case 3:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 4));
                break;
            default:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 0));
                break;
        }
    }
}
