// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p29 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k39 b;

    public /* synthetic */ p29(k39 k39Var, byte b) {
        this.a = b;
        this.b = k39Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        k39 k39Var = this.b;
        switch (b) {
            case 0:
                k39Var.f(true);
                etc etcVar = k39Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                etcVar.f(i, k39Var.e.f(i) + 1);
                e eVar = k39Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                k39Var.r();
                break;
            default:
                k39Var.e.b(new p29(k39Var, (byte) 0), (String) obj);
                break;
        }
    }
}
