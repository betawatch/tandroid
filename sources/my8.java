// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my8 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ my8(ty8 ty8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = ty8Var;
        this.c = savedStarGift;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        ty8 ty8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ty8Var.a.e.b(new my8(ty8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                cla claVar = ty8Var.a;
                z1b z1bVar = claVar.e;
                int i = tL_starGiftCollection.collection_id;
                z1bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                z1bVar.a(i, arrayList);
                claVar.f(true);
                aoc aocVar = claVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                aocVar.e(i2, claVar.e.f(i2) + 1);
                e eVar = claVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                claVar.o();
                p31.b0(eVar).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131750346, xza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
