// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ti5(xo6 xo6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = xo6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                cn.g3(new mv1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                xo6 xo6Var = (xo6) obj;
                if (tLObject instanceof Vector) {
                    cn.g3(new mv1((Object) xo6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ti5(f38 f38Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = f38Var;
        this.c = i;
        this.b = z;
    }
}
