// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class e95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e95(ve6 ve6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = ve6Var;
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
                ve6 ve6Var = (ve6) obj;
                if (tLObject instanceof Vector) {
                    gl.d3(new dt1((Object) ve6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ e95(jr7 jr7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = jr7Var;
        this.c = i;
        this.b = z;
    }
}
