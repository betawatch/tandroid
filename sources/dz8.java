// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz8 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ dz8(kz8 kz8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = kz8Var;
        this.c = savedStarGift;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        kz8 kz8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                kz8Var.a.e.b(new dz8(kz8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                rla rlaVar = kz8Var.a;
                s2b s2bVar = rlaVar.e;
                int i = tL_starGiftCollection.collection_id;
                s2bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                s2bVar.a(i, arrayList);
                rlaVar.f(true);
                voc vocVar = rlaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                vocVar.e(i2, rlaVar.e.f(i2) + 1);
                e eVar = rlaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                rlaVar.o();
                b41.b0(eVar).R(savedStarGift.gift.getDocument(), ol.T2(pf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
