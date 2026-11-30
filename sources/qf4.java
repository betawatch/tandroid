// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf4 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg4 b;

    public /* synthetic */ qf4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.finishFragment();
                break;
            case 1:
            case 3:
                qg4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                qg4Var.q0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
