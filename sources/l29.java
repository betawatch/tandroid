// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l29 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g39 b;

    public /* synthetic */ l29(g39 g39Var, byte b) {
        this.a = b;
        this.b = g39Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.f(true);
                usc uscVar = g39Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                uscVar.f(i, g39Var.e.f(i) + 1);
                e eVar = g39Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                g39Var.r();
                break;
            default:
                g39Var.e.b(new l29(g39Var, (byte) 0), (String) obj);
                break;
        }
    }
}
