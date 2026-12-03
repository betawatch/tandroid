// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz8 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ gz8(lz8 lz8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = lz8Var;
        this.c = savedStarGift;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        lz8 lz8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                lz8Var.a.e.b(new gz8(lz8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                sla slaVar = lz8Var.a;
                s2b s2bVar = slaVar.e;
                int i = tL_starGiftCollection.collection_id;
                s2bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                s2bVar.a(i, arrayList);
                slaVar.f(true);
                voc vocVar = slaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                vocVar.e(i2, slaVar.e.f(i2) + 1);
                e eVar = slaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                slaVar.q();
                c41.b0(eVar).R(savedStarGift.gift.getDocument(), pl.U2(qf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
