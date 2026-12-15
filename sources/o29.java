// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o29 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j39 b;

    public /* synthetic */ o29(j39 j39Var, byte b) {
        this.a = b;
        this.b = j39Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        j39 j39Var = this.b;
        switch (b) {
            case 0:
                j39Var.f(true);
                ctc ctcVar = j39Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                ctcVar.f(i, j39Var.e.f(i) + 1);
                e eVar = j39Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                j39Var.r();
                break;
            default:
                j39Var.e.b(new o29(j39Var, (byte) 0), (String) obj);
                break;
        }
    }
}
