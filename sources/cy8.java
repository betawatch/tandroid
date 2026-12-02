// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy8 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy8 b;

    public /* synthetic */ cy8(xy8 xy8Var, byte b) {
        this.a = b;
        this.b = xy8Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        xy8 xy8Var = this.b;
        switch (b) {
            case 0:
                xy8Var.f(true);
                aoc aocVar = xy8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                aocVar.e(i, xy8Var.e.f(i) + 1);
                e eVar = xy8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                xy8Var.o();
                break;
            default:
                xy8Var.e.b(new cy8(xy8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
