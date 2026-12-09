// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f29 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k29 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ f29(k29 k29Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = k29Var;
        this.c = savedStarGift;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        k29 k29Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                k29Var.a.e.b(new f29(k29Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                goa goaVar = k29Var.a;
                i5b i5bVar = goaVar.e;
                int i = tL_starGiftCollection.collection_id;
                i5bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                i5bVar.a(i, arrayList);
                goaVar.f(true);
                lrc lrcVar = goaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                lrcVar.e(i2, goaVar.e.f(i2) + 1);
                e eVar = goaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).u3(true);
                }
                goaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(kh6.a0(null, null, 2131750347, h3b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
