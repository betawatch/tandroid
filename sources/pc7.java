// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pc7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                wc7 wc7Var = (wc7) frameLayout;
                Context context = (Context) obj3;
                bd7 bd7Var = (bd7) obj2;
                bd7 bd7Var2 = (bd7) obj;
                cd7 cd7Var = wc7Var.g0;
                hc7 hc7Var = cd7Var.d;
                if (!z) {
                    new v41(cd7Var, cd7Var.J).Q(R.raw.star_premium_2, 36, nm.S2(fj6.M0(2131750501, null), -1, 0, new nc7(wc7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = hc7Var.k;
                    hc7Var.k = !z2;
                    cd7Var.y = false;
                    if (z2) {
                        hc7Var.l = false;
                        if (bd7Var != null) {
                            bd7Var.a(false, true);
                        }
                    }
                    bd7Var2.a(hc7Var.k, true);
                    wc7Var.i();
                    wc7Var.l(true);
                    break;
                }
            default:
                atc atcVar = (atc) obj3;
                voc vocVar = (voc) obj2;
                h16 h16Var = (h16) obj;
                eqa eqaVar = ((i49) frameLayout).a;
                if (z) {
                    eqaVar.e.k(atcVar.collection_id, vocVar);
                    v41.b0(eqaVar.a).R(vocVar.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131749914, v4b.s1(vocVar.gift), atcVar.title))).j();
                } else {
                    x6b x6bVar = eqaVar.e;
                    int i = atcVar.collection_id;
                    x6bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(vocVar);
                    x6bVar.a(i, arrayList);
                    v41.b0(eqaVar.a).R(vocVar.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131750273, v4b.s1(vocVar.gift), atcVar.title))).j();
                }
                h16Var.v();
                eqaVar.r();
                break;
        }
    }
}
