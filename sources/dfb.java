// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dfb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zfb b;

    public /* synthetic */ dfb(zfb zfbVar, byte b) {
        this.a = b;
        this.b = zfbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 1));
                break;
            case 1:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 2));
                break;
            case 2:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 3));
                break;
            case 3:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 4));
                break;
            default:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 0));
                break;
        }
    }
}
