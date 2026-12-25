// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pi5(uo6 uo6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = uo6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                cn.g3(new kv1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                uo6 uo6Var = (uo6) obj;
                if (tLObject instanceof Vector) {
                    cn.g3(new kv1((Object) uo6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ pi5(r28 r28Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = r28Var;
        this.c = i;
        this.b = z;
    }
}
