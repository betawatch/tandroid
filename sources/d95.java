// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class d95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d95(ue6 ue6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = ue6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                gl.d3(new dt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                ue6 ue6Var = (ue6) obj;
                if (tLObject instanceof Vector) {
                    gl.d3(new dt1((Object) ue6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ d95(kr7 kr7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = kr7Var;
        this.c = i;
        this.b = z;
    }
}
