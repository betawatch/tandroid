// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r29 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m39 b;

    public /* synthetic */ r29(m39 m39Var, byte b) {
        this.a = b;
        this.b = m39Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        m39 m39Var = this.b;
        switch (b) {
            case 0:
                m39Var.f(true);
                gtc gtcVar = m39Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                gtcVar.f(i, m39Var.e.f(i) + 1);
                e eVar = m39Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                m39Var.r();
                break;
            default:
                m39Var.e.b(new r29(m39Var, (byte) 0), (String) obj);
                break;
        }
    }
}
