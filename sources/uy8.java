// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy8 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz8 b;

    public /* synthetic */ uy8(pz8 pz8Var, byte b) {
        this.a = b;
        this.b = pz8Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        pz8 pz8Var = this.b;
        switch (b) {
            case 0:
                pz8Var.f(true);
                voc vocVar = pz8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                vocVar.e(i, pz8Var.e.f(i) + 1);
                e eVar = pz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                pz8Var.q();
                break;
            default:
                pz8Var.e.b(new uy8(pz8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
