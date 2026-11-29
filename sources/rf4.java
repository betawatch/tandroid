// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf4 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg4 b;

    public /* synthetic */ rf4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                rg4Var.finishFragment();
                break;
            case 1:
            case 3:
                rg4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                rg4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
