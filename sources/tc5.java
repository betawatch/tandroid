// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tc5(ki6 ki6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = ki6Var;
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
                ki6 ki6Var = (ki6) obj;
                if (tLObject instanceof Vector) {
                    bm.f3(new wt1((Object) ki6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ tc5(qv7 qv7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = qv7Var;
        this.c = i;
        this.b = z;
    }
}
