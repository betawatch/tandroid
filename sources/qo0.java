// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ zmc c;

    public /* synthetic */ qo0(zmc zmcVar, zmc zmcVar2, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = zmcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new jy6(tL_error, this.b, this.c));
                break;
            default:
                bm.f3(new cg7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
