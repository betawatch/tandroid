// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d39 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i39 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ d39(i39 i39Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = i39Var;
        this.c = savedStarGift;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        i39 i39Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                i39Var.a.e.b(new d39(i39Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                opa opaVar = i39Var.a;
                w6b w6bVar = opaVar.e;
                int i = tL_starGiftCollection.collection_id;
                w6bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                w6bVar.a(i, arrayList);
                opaVar.f(true);
                gtc gtcVar = opaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                gtcVar.f(i2, opaVar.e.f(i2) + 1);
                e eVar = opaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                opaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(ki6.a0(null, null, 2131750344, v4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
