// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ cxc c;

    public /* synthetic */ fq0(cxc cxcVar, cxc cxcVar2, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = cxcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new z47(tL_error, this.b, this.c));
                break;
            default:
                cn.g3(new xl7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
