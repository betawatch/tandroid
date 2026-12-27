// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ii5(oo6 oo6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = oo6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                an.h3(new ev1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                oo6 oo6Var = (oo6) obj;
                if (tLObject instanceof Vector) {
                    an.h3(new ev1((Object) oo6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ii5(m28 m28Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = m28Var;
        this.c = i;
        this.b = z;
    }
}
