// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tc7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                bd7 bd7Var = (bd7) frameLayout;
                Context context = (Context) obj3;
                gd7 gd7Var = (gd7) obj2;
                gd7 gd7Var2 = (gd7) obj;
                hd7 hd7Var = bd7Var.d0;
                jc7 jc7Var = hd7Var.d;
                if (!z) {
                    new j41(hd7Var, hd7Var.G).Q(R.raw.star_premium_2, 36, bm.R2(wi6.M0(2131750534, null), -1, 0, new rc7(bd7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = jc7Var.k;
                    jc7Var.k = !z2;
                    hd7Var.y = false;
                    if (z2) {
                        jc7Var.l = false;
                        if (gd7Var != null) {
                            gd7Var.a(false, true);
                        }
                    }
                    gd7Var2.a(jc7Var.k, true);
                    bd7Var.i();
                    bd7Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                g16 g16Var = (g16) obj;
                mra mraVar = ((x49) frameLayout).a;
                if (z) {
                    mraVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    j41.b0(mraVar.a).R(savedStarGift.gift.getDocument(), bm.W2(wi6.a0(null, null, 2131749948, o6b.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    q8b q8bVar = mraVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    q8bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    q8bVar.a(i, arrayList);
                    j41.b0(mraVar.a).R(savedStarGift.gift.getDocument(), bm.W2(wi6.a0(null, null, 2131750307, o6b.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                g16Var.v();
                mraVar.r();
                break;
        }
    }
}
