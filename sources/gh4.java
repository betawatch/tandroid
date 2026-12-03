// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh4 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi4 b;

    public /* synthetic */ gh4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                gi4Var.finishFragment();
                break;
            case 1:
            case 3:
                gi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                gi4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
