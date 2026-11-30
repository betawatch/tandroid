// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv8 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw8 b;

    public /* synthetic */ pv8(kw8 kw8Var, byte b) {
        this.a = b;
        this.b = kw8Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        kw8 kw8Var = this.b;
        switch (b) {
            case 0:
                kw8Var.f(true);
                llc llcVar = kw8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                llcVar.e(i, kw8Var.e.f(i) + 1);
                e eVar = kw8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                kw8Var.o();
                break;
            default:
                kw8Var.e.b(new pv8(kw8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
