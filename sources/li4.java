// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li4 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;

    public /* synthetic */ li4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                kj4Var.finishFragment();
                break;
            case 1:
            case 3:
                kj4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                kj4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
