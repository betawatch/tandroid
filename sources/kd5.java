// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyc b;

    public /* synthetic */ kd5(dyc dycVar, byte b) {
        this.a = b;
        this.b = dycVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new ey2(dycVar, tLObject, tL_error, (byte) 1));
                break;
            case 1:
                cn.g3(new ey2(dycVar, tLObject, tL_error, (byte) 2));
                break;
            default:
                cn.g3(new ey2(dycVar, tLObject, tL_error, (byte) 3));
                break;
        }
    }
}
