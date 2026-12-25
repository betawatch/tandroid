// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka9 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa9 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ ka9(pa9 pa9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = savedStarGift;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        pa9 pa9Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                pa9Var.a.e.b(new ka9(pa9Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                dya dyaVar = pa9Var.a;
                pfb pfbVar = dyaVar.e;
                int i = tL_starGiftCollection.collection_id;
                pfbVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                pfbVar.a(i, arrayList);
                dyaVar.f(true);
                n4d n4dVar = dyaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                n4dVar.f(i2, dyaVar.e.f(i2) + 1);
                e eVar = dyaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                dyaVar.r();
                b61.b0(eVar).R(savedStarGift.gift.getDocument(), cn.W2(uo6.a0(null, null, 2131750273, ndb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
