// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix8 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ ix8(px8 px8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = px8Var;
        this.c = savedStarGift;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        px8 px8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                px8Var.a.e.b(new ix8(px8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                wja wjaVar = px8Var.a;
                t0b t0bVar = wjaVar.e;
                int i = tL_starGiftCollection.collection_id;
                t0bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                t0bVar.a(i, arrayList);
                wjaVar.f(true);
                tmc tmcVar = wjaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                tmcVar.e(i2, wjaVar.e.f(i2) + 1);
                e eVar = wjaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                wjaVar.o();
                e31.b0(eVar).R(savedStarGift.gift.getDocument(), hl.T2(xd6.a0(null, null, 2131750346, sya.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
