// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb9 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb9 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ fb9(kb9 kb9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = kb9Var;
        this.c = savedStarGift;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        kb9 kb9Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                kb9Var.a.e.b(new fb9(kb9Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                uya uyaVar = kb9Var.a;
                igb igbVar = uyaVar.e;
                int i = tL_starGiftCollection.collection_id;
                igbVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                igbVar.a(i, arrayList);
                uyaVar.f(true);
                epe epeVar = uyaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                epeVar.f(i2, uyaVar.e.f(i2) + 1);
                e eVar = uyaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                uyaVar.r();
                x51.b0(eVar).R(savedStarGift.gift.getDocument(), an.X2(qo6.a0(null, null, 2131750273, geb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
