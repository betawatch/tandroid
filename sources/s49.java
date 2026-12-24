// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s49 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x49 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ s49(x49 x49Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = x49Var;
        this.c = savedStarGift;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        x49 x49Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                x49Var.a.e.b(new s49(x49Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                mra mraVar = x49Var.a;
                q8b q8bVar = mraVar.e;
                int i = tL_starGiftCollection.collection_id;
                q8bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                q8bVar.a(i, arrayList);
                mraVar.f(true);
                nwc nwcVar = mraVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                nwcVar.f(i2, mraVar.e.f(i2) + 1);
                e eVar = mraVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).x3(true);
                }
                mraVar.r();
                j41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.W2(wi6.a0(null, null, 2131750307, o6b.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
