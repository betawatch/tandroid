// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj4 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik4 b;

    public /* synthetic */ jj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                ik4Var.finishFragment();
                break;
            case 1:
            case 3:
                ik4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                ik4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
