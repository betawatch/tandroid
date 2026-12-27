// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u99 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa9 b;

    public /* synthetic */ u99(pa9 pa9Var, byte b) {
        this.a = b;
        this.b = pa9Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                pa9Var.f(true);
                pne pneVar = pa9Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                pneVar.f(i, pa9Var.e.f(i) + 1);
                e eVar = pa9Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                pa9Var.r();
                break;
            default:
                pa9Var.e.b(new u99(pa9Var, (byte) 0), (String) obj);
                break;
        }
    }
}
