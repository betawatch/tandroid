// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b39 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g39 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ b39(g39 g39Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = g39Var;
        this.c = savedStarGift;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        g39 g39Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                g39Var.a.e.b(new b39(g39Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                mpa mpaVar = g39Var.a;
                u6b u6bVar = mpaVar.e;
                int i = tL_starGiftCollection.collection_id;
                u6bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                u6bVar.a(i, arrayList);
                mpaVar.f(true);
                etc etcVar = mpaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                etcVar.f(i2, mpaVar.e.f(i2) + 1);
                e eVar = mpaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                mpaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(ii6.a0(null, null, 2131750344, t4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
