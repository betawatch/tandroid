// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kb7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                sb7 sb7Var = (sb7) frameLayout;
                Context context = (Context) obj3;
                xb7 xb7Var = (xb7) obj2;
                xb7 xb7Var2 = (xb7) obj;
                yb7 yb7Var = sb7Var.d0;
                bb7 bb7Var = yb7Var.d;
                if (!z) {
                    new m41(yb7Var, yb7Var.G).Q(R.raw.star_premium_2, 36, bm.Q2(fi6.M0(2131750537, null), -1, 0, new ib7(sb7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = bb7Var.k;
                    bb7Var.k = !z2;
                    yb7Var.y = false;
                    if (z2) {
                        bb7Var.l = false;
                        if (xb7Var != null) {
                            xb7Var.a(false, true);
                        }
                    }
                    xb7Var2.a(bb7Var.k, true);
                    sb7Var.i();
                    sb7Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                q06 q06Var = (q06) obj;
                ipa ipaVar = ((c39) frameLayout).a;
                if (z) {
                    ipaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    m41.b0(ipaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(fi6.a0(null, null, 2131749985, p4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    q6b q6bVar = ipaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    q6bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    q6bVar.a(i, arrayList);
                    m41.b0(ipaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(fi6.a0(null, null, 2131750344, p4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                q06Var.v();
                ipaVar.r();
                break;
        }
    }
}
