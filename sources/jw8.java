// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw8 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ jw8(qw8 qw8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = qw8Var;
        this.c = savedStarGift;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        qw8 qw8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                qw8Var.a.e.b(new jw8(qw8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                xia xiaVar = qw8Var.a;
                uza uzaVar = xiaVar.e;
                int i = tL_starGiftCollection.collection_id;
                uzaVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                uzaVar.a(i, arrayList);
                xiaVar.f(true);
                wlc wlcVar = xiaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                wlcVar.e(i2, xiaVar.e.f(i2) + 1);
                e eVar = xiaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).n3(true);
                }
                xiaVar.o();
                d41.b0(eVar).R(savedStarGift.gift.getDocument(), hm.S2(nd6.a0(null, null, 2131750322, sxa.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
