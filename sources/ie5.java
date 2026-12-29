// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ie5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ie5(fj6 fj6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = fj6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                nm.h3(new tt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                fj6 fj6Var = (fj6) obj;
                if (tLObject instanceof Vector) {
                    nm.h3(new tt1((Object) fj6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ie5(ax7 ax7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = ax7Var;
        this.c = i;
        this.b = z;
    }
}
