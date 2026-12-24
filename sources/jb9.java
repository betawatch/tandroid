// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb9 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob9 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ jb9(ob9 ob9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = ob9Var;
        this.c = savedStarGift;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        ob9 ob9Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ob9Var.a.e.b(new jb9(ob9Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                dza dzaVar = ob9Var.a;
                ogb ogbVar = dzaVar.e;
                int i = tL_starGiftCollection.collection_id;
                ogbVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                ogbVar.a(i, arrayList);
                dzaVar.f(true);
                y5d y5dVar = dzaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                y5dVar.f(i2, dzaVar.e.f(i2) + 1);
                e eVar = dzaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                dzaVar.r();
                d61.b0(eVar).R(savedStarGift.gift.getDocument(), cn.W2(xo6.a0(null, null, 2131750274, meb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
