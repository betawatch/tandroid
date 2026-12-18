// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hh7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                ph7 ph7Var = (ph7) frameLayout;
                Context context = (Context) obj3;
                uh7 uh7Var = (uh7) obj2;
                uh7 uh7Var2 = (uh7) obj;
                vh7 vh7Var = ph7Var.g0;
                yg7 yg7Var = vh7Var.d;
                if (!z) {
                    new d51(vh7Var, vh7Var.J).Q(R.raw.star_premium_2, 36, cm.Q2(on6.M0(2131750537, null), -1, 0, new fh7(ph7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = yg7Var.k;
                    yg7Var.k = !z2;
                    vh7Var.y = false;
                    if (z2) {
                        yg7Var.l = false;
                        if (uh7Var != null) {
                            uh7Var.a(false, true);
                        }
                    }
                    uh7Var2.a(yg7Var.k, true);
                    ph7Var.i();
                    ph7Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                y56 y56Var = (y56) obj;
                mxa mxaVar = ((aa9) frameLayout).a;
                if (z) {
                    mxaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    d51.b0(mxaVar.a).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131749961, pcb.q1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    qeb qebVar = mxaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    qebVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    qebVar.a(i, arrayList);
                    d51.b0(mxaVar.a).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131750320, pcb.q1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                y56Var.v();
                mxaVar.r();
                break;
        }
    }
}
