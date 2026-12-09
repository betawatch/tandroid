// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t19 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o29 b;

    public /* synthetic */ t19(o29 o29Var, byte b) {
        this.a = b;
        this.b = o29Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        o29 o29Var = this.b;
        switch (b) {
            case 0:
                o29Var.f(true);
                lrc lrcVar = o29Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                lrcVar.e(i, o29Var.e.f(i) + 1);
                e eVar = o29Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).u3(true);
                }
                o29Var.r();
                break;
            default:
                o29Var.e.b(new t19(o29Var, (byte) 0), (String) obj);
                break;
        }
    }
}
