// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dd5(wi6 wi6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = wi6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                bm.g3(new pt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                wi6 wi6Var = (wi6) obj;
                if (tLObject instanceof Vector) {
                    bm.g3(new pt1((Object) wi6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ dd5(tw7 tw7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = tw7Var;
        this.c = i;
        this.b = z;
    }
}
