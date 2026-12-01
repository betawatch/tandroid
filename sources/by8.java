// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by8 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy8 b;

    public /* synthetic */ by8(wy8 wy8Var, byte b) {
        this.a = b;
        this.b = wy8Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        wy8 wy8Var = this.b;
        switch (b) {
            case 0:
                wy8Var.f(true);
                wnc wncVar = wy8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                wncVar.e(i, wy8Var.e.f(i) + 1);
                e eVar = wy8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                wy8Var.o();
                break;
            default:
                wy8Var.e.b(new by8(wy8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
