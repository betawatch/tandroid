// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi4 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj4 b;

    public /* synthetic */ oi4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                nj4Var.finishFragment();
                break;
            case 1:
            case 3:
                nj4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                nj4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
