// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class na5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ na5(fg6 fg6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = fg6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                ul.e3(new vt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                fg6 fg6Var = (fg6) obj;
                if (tLObject instanceof Vector) {
                    ul.e3(new vt1((Object) fg6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ na5(ut7 ut7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = ut7Var;
        this.c = i;
        this.b = z;
    }
}
