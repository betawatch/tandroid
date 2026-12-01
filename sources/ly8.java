// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly8 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ ly8(sy8 sy8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = sy8Var;
        this.c = savedStarGift;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        sy8 sy8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                sy8Var.a.e.b(new ly8(sy8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                bla blaVar = sy8Var.a;
                x1b x1bVar = blaVar.e;
                int i = tL_starGiftCollection.collection_id;
                x1bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                x1bVar.a(i, arrayList);
                blaVar.f(true);
                wnc wncVar = blaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                wncVar.e(i2, blaVar.e.f(i2) + 1);
                e eVar = blaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                blaVar.o();
                p31.b0(eVar).R(savedStarGift.gift.getDocument(), gl.T2(ve6.a0(null, null, 2131750346, wza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
