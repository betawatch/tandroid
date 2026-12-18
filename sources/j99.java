// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j99 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea9 b;

    public /* synthetic */ j99(ea9 ea9Var, byte b) {
        this.a = b;
        this.b = ea9Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        ea9 ea9Var = this.b;
        switch (b) {
            case 0:
                ea9Var.f(true);
                o3d o3dVar = ea9Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                o3dVar.f(i, ea9Var.e.f(i) + 1);
                e eVar = ea9Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).C3(true);
                }
                ea9Var.r();
                break;
            default:
                ea9Var.e.b(new j99(ea9Var, (byte) 0), (String) obj);
                break;
        }
    }
}
