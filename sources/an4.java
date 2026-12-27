// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an4 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn4 b;

    public /* synthetic */ an4(zn4 zn4Var, byte b) {
        this.a = b;
        this.b = zn4Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        zn4 zn4Var = this.b;
        switch (b) {
            case 0:
                zn4Var.finishFragment();
                break;
            case 1:
            case 3:
                zn4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                zn4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
