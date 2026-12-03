// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g97 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g97(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                o97 o97Var = (o97) frameLayout;
                Context context = (Context) obj3;
                t97 t97Var = (t97) obj2;
                t97 t97Var2 = (t97) obj;
                u97 u97Var = o97Var.d0;
                w87 w87Var = u97Var.d;
                if (!z) {
                    new b41(u97Var, u97Var.G).Q(R.raw.star_premium_2, 36, ol.O2(of6.M0(2131750535, null), -1, 0, new e97(o97Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = w87Var.k;
                    w87Var.k = !z2;
                    u97Var.y = false;
                    if (z2) {
                        w87Var.l = false;
                        if (t97Var != null) {
                            t97Var.a(false, true);
                        }
                    }
                    t97Var2.a(w87Var.k, true);
                    o97Var.i();
                    o97Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                by5 by5Var = (by5) obj;
                qla qlaVar = ((jz8) frameLayout).a;
                if (z) {
                    qlaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    b41.b0(qlaVar.a).R(savedStarGift.gift.getDocument(), ol.T2(of6.a0(null, null, 2131749987, p0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    r2b r2bVar = qlaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    r2bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    r2bVar.a(i, arrayList);
                    b41.b0(qlaVar.a).R(savedStarGift.gift.getDocument(), ol.T2(of6.a0(null, null, 2131750346, p0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                by5Var.v();
                qlaVar.o();
                break;
        }
    }
}
