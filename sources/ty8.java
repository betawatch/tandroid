// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty8 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz8 b;

    public /* synthetic */ ty8(oz8 oz8Var, byte b) {
        this.a = b;
        this.b = oz8Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        oz8 oz8Var = this.b;
        switch (b) {
            case 0:
                oz8Var.f(true);
                voc vocVar = oz8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                vocVar.e(i, oz8Var.e.f(i) + 1);
                e eVar = oz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                oz8Var.o();
                break;
            default:
                oz8Var.e.b(new ty8(oz8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
