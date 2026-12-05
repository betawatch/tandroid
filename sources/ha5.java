// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ha5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ha5(ag6 ag6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = ag6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                pl.e3(new qt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                ag6 ag6Var = (ag6) obj;
                if (tLObject instanceof Vector) {
                    pl.e3(new qt1((Object) ag6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ha5(nt7 nt7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = nt7Var;
        this.c = i;
        this.b = z;
    }
}
