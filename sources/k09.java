// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k09 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f19 b;

    public /* synthetic */ k09(f19 f19Var, byte b) {
        this.a = b;
        this.b = f19Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        f19 f19Var = this.b;
        switch (b) {
            case 0:
                f19Var.f(true);
                sqc sqcVar = f19Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                sqcVar.e(i, f19Var.e.f(i) + 1);
                e eVar = f19Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).u3(true);
                }
                f19Var.r();
                break;
            default:
                f19Var.e.b(new k09(f19Var, (byte) 0), (String) obj);
                break;
        }
    }
}
