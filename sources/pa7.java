// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pa7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                ya7 ya7Var = (ya7) frameLayout;
                Context context = (Context) obj3;
                db7 db7Var = (db7) obj2;
                db7 db7Var2 = (db7) obj;
                eb7 eb7Var = ya7Var.d0;
                ga7 ga7Var = eb7Var.d;
                if (!z) {
                    new m41(eb7Var, eb7Var.G).Q(R.raw.star_premium_2, 36, am.Q2(jh6.M0(2131750537, null), -1, 0, new na7(ya7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = ga7Var.k;
                    ga7Var.k = !z2;
                    eb7Var.y = false;
                    if (z2) {
                        ga7Var.l = false;
                        if (db7Var != null) {
                            db7Var.a(false, true);
                        }
                    }
                    db7Var2.a(ga7Var.k, true);
                    ya7Var.i();
                    ya7Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                uz5 uz5Var = (uz5) obj;
                aoa aoaVar = ((z19) frameLayout).a;
                if (z) {
                    aoaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    m41.b0(aoaVar.a).R(savedStarGift.gift.getDocument(), am.V2(jh6.a0(null, null, 2131749989, d3b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    e5b e5bVar = aoaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    e5bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    e5bVar.a(i, arrayList);
                    m41.b0(aoaVar.a).R(savedStarGift.gift.getDocument(), am.V2(jh6.a0(null, null, 2131750348, d3b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                uz5Var.v();
                aoaVar.r();
                break;
        }
    }
}
