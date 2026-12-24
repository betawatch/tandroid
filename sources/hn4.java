// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn4 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go4 b;

    public /* synthetic */ hn4(go4 go4Var, byte b) {
        this.a = b;
        this.b = go4Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        go4 go4Var = this.b;
        switch (b) {
            case 0:
                go4Var.finishFragment();
                break;
            case 1:
            case 3:
                go4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                go4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
