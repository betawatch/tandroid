// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oc5(fi6 fi6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = fi6Var;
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
                fi6 fi6Var = (fi6) obj;
                if (tLObject instanceof Vector) {
                    bm.f3(new wt1((Object) fi6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ oc5(kv7 kv7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = kv7Var;
        this.c = i;
        this.b = z;
    }
}
