// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class sb5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sb5(kh6 kh6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = kh6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                bm.f3(new zt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                kh6 kh6Var = (kh6) obj;
                if (tLObject instanceof Vector) {
                    bm.f3(new zt1((Object) kh6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ sb5(zu7 zu7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = zu7Var;
        this.c = i;
        this.b = z;
    }
}
