// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ob7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                wb7 wb7Var = (wb7) frameLayout;
                Context context = (Context) obj3;
                bc7 bc7Var = (bc7) obj2;
                bc7 bc7Var2 = (bc7) obj;
                cc7 cc7Var = wb7Var.d0;
                eb7 eb7Var = cc7Var.d;
                if (!z) {
                    new m41(cc7Var, cc7Var.G).Q(R.raw.star_premium_2, 36, bm.Q2(hi6.M0(2131750537, null), -1, 0, new mb7(wb7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = eb7Var.k;
                    eb7Var.k = !z2;
                    cc7Var.y = false;
                    if (z2) {
                        eb7Var.l = false;
                        if (bc7Var != null) {
                            bc7Var.a(false, true);
                        }
                    }
                    bc7Var2.a(eb7Var.k, true);
                    wb7Var.i();
                    wb7Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                s06 s06Var = (s06) obj;
                lpa lpaVar = ((f39) frameLayout).a;
                if (z) {
                    lpaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    m41.b0(lpaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(hi6.a0(null, null, 2131749985, s4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    t6b t6bVar = lpaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    t6bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    t6bVar.a(i, arrayList);
                    m41.b0(lpaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(hi6.a0(null, null, 2131750344, s4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                s06Var.v();
                lpaVar.r();
                break;
        }
    }
}
