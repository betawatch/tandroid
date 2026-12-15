// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi4 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj4 b;

    public /* synthetic */ oi4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override // zmc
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
