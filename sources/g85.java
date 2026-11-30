// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g85 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g85(xd6 xd6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = xd6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                hl.d3(new rs1(obj, (Object) tLObject, this.c, this.b, (byte) 4));
                break;
            case 1:
                xd6 xd6Var = (xd6) obj;
                if (tLObject instanceof Vector) {
                    hl.d3(new rs1((Object) xd6Var, tLObject, this.b, this.c, (byte) 6));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ g85(hq7 hq7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = hq7Var;
        this.c = i;
        this.b = z;
    }
}
