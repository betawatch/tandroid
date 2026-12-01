// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg4 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh4 b;

    public /* synthetic */ lg4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.finishFragment();
                break;
            case 1:
            case 3:
                lh4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                lh4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
