// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni4 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj4 b;

    public /* synthetic */ ni4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                mj4Var.finishFragment();
                break;
            case 1:
            case 3:
                mj4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                mj4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
