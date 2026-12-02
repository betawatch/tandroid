// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n87 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n87(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                v87 v87Var = (v87) frameLayout;
                Context context = (Context) obj3;
                a97 a97Var = (a97) obj2;
                a97 a97Var2 = (a97) obj;
                b97 b97Var = v87Var.d0;
                d87 d87Var = b97Var.d;
                if (!z) {
                    new p31(b97Var, b97Var.G).Q(R.raw.star_premium_2, 36, gl.O2(ue6.M0(2131750535, null), -1, 0, new l87(v87Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = d87Var.k;
                    d87Var.k = !z2;
                    b97Var.y = false;
                    if (z2) {
                        d87Var.l = false;
                        if (a97Var != null) {
                            a97Var.a(false, true);
                        }
                    }
                    a97Var2.a(d87Var.k, true);
                    v87Var.i();
                    v87Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                hx5 hx5Var = (hx5) obj;
                cla claVar = ((ty8) frameLayout).a;
                if (z) {
                    claVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    p31.b0(claVar.a).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131749987, xza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    z1b z1bVar = claVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    z1bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    z1bVar.a(i, arrayList);
                    p31.b0(claVar.a).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131750346, xza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                hx5Var.v();
                claVar.o();
                break;
        }
    }
}
