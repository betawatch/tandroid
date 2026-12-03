// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz8 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ cz8(jz8 jz8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = jz8Var;
        this.c = savedStarGift;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        jz8 jz8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                jz8Var.a.e.b(new cz8(jz8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                qla qlaVar = jz8Var.a;
                r2b r2bVar = qlaVar.e;
                int i = tL_starGiftCollection.collection_id;
                r2bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                r2bVar.a(i, arrayList);
                qlaVar.f(true);
                uoc uocVar = qlaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                uocVar.e(i2, qlaVar.e.f(i2) + 1);
                e eVar = qlaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                qlaVar.o();
                b41.b0(eVar).R(savedStarGift.gift.getDocument(), ol.T2(of6.a0(null, null, 2131750346, p0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
