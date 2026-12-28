// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij4 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk4 b;

    public /* synthetic */ ij4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                hk4Var.finishFragment();
                break;
            case 1:
            case 3:
                hk4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                hk4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
