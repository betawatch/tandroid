// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm4 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn4 b;

    public /* synthetic */ dm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                bn4Var.finishFragment();
                break;
            case 1:
            case 3:
                bn4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                bn4Var.y0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
