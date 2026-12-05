// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh4 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri4 b;

    public /* synthetic */ rh4(ri4 ri4Var, byte b) {
        this.a = b;
        this.b = ri4Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        ri4 ri4Var = this.b;
        switch (b) {
            case 0:
                ri4Var.finishFragment();
                break;
            case 1:
            case 3:
                ri4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                ri4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
