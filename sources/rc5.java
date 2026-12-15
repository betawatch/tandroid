// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rc5(ii6 ii6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = ii6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                bm.f3(new wt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                ii6 ii6Var = (ii6) obj;
                if (tLObject instanceof Vector) {
                    bm.f3(new wt1((Object) ii6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ rc5(ov7 ov7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = ov7Var;
        this.c = i;
        this.b = z;
    }
}
