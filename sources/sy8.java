// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy8 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz8 b;

    public /* synthetic */ sy8(nz8 nz8Var, byte b) {
        this.a = b;
        this.b = nz8Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        nz8 nz8Var = this.b;
        switch (b) {
            case 0:
                nz8Var.f(true);
                uoc uocVar = nz8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                uocVar.e(i, nz8Var.e.f(i) + 1);
                e eVar = nz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                nz8Var.o();
                break;
            default:
                nz8Var.e.b(new sy8(nz8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
