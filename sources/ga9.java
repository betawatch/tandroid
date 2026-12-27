// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga9 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la9 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ ga9(la9 la9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = la9Var;
        this.c = savedStarGift;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        la9 la9Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                la9Var.a.e.b(new ga9(la9Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                vxa vxaVar = la9Var.a;
                jfb jfbVar = vxaVar.e;
                int i = tL_starGiftCollection.collection_id;
                jfbVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                jfbVar.a(i, arrayList);
                vxaVar.f(true);
                pne pneVar = vxaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                pneVar.f(i2, vxaVar.e.f(i2) + 1);
                e eVar = vxaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                vxaVar.r();
                w51.b0(eVar).R(savedStarGift.gift.getDocument(), an.X2(oo6.a0(null, null, 2131750273, hdb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
