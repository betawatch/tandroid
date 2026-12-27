// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta9 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob9 b;

    public /* synthetic */ ta9(ob9 ob9Var, byte b) {
        this.a = b;
        this.b = ob9Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        ob9 ob9Var = this.b;
        switch (b) {
            case 0:
                ob9Var.f(true);
                epe epeVar = ob9Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                epeVar.f(i, ob9Var.e.f(i) + 1);
                e eVar = ob9Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                ob9Var.r();
                break;
            default:
                ob9Var.e.b(new ta9(ob9Var, (byte) 0), (String) obj);
                break;
        }
    }
}
