// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ji7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                ri7 ri7Var = (ri7) frameLayout;
                Context context = (Context) obj3;
                wi7 wi7Var = (wi7) obj2;
                wi7 wi7Var2 = (wi7) obj;
                xi7 xi7Var = ri7Var.g0;
                zh7 zh7Var = xi7Var.d;
                if (!z) {
                    new x51(xi7Var, xi7Var.J).Q(R.raw.star_premium_2, 36, an.S2(qo6.M0(2131750501, null), -1, 0, new hi7(ri7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = zh7Var.k;
                    zh7Var.k = !z2;
                    xi7Var.y = false;
                    if (z2) {
                        zh7Var.l = false;
                        if (wi7Var != null) {
                            wi7Var.a(false, true);
                        }
                    }
                    wi7Var2.a(zh7Var.k, true);
                    ri7Var.i();
                    ri7Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                y66 y66Var = (y66) obj;
                uya uyaVar = ((kb9) frameLayout).a;
                if (z) {
                    uyaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    x51.b0(uyaVar.a).R(savedStarGift.gift.getDocument(), an.X2(qo6.a0(null, null, 2131749914, geb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    igb igbVar = uyaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    igbVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    igbVar.a(i, arrayList);
                    x51.b0(uyaVar.a).R(savedStarGift.gift.getDocument(), an.X2(qo6.a0(null, null, 2131750273, geb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                y66Var.v();
                uyaVar.r();
                break;
        }
    }
}
