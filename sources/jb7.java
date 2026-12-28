// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jb7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                qb7 qb7Var = (qb7) frameLayout;
                Context context = (Context) obj3;
                vb7 vb7Var = (vb7) obj2;
                vb7 vb7Var2 = (vb7) obj;
                wb7 wb7Var = qb7Var.g0;
                bb7 bb7Var = wb7Var.d;
                if (!z) {
                    new u41(wb7Var, wb7Var.J).Q(R.raw.star_premium_2, 36, nm.S2(ki6.M0(2131750501, null), -1, 0, new hb7(qb7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = bb7Var.k;
                    bb7Var.k = !z2;
                    wb7Var.y = false;
                    if (z2) {
                        bb7Var.l = false;
                        if (vb7Var != null) {
                            vb7Var.a(false, true);
                        }
                    }
                    vb7Var2.a(bb7Var.k, true);
                    qb7Var.i();
                    qb7Var.l(true);
                    break;
                }
            default:
                iqc iqcVar = (iqc) obj3;
                dmc dmcVar = (dmc) obj2;
                g16 g16Var = (g16) obj;
                loa loaVar = ((q29) frameLayout).a;
                if (z) {
                    loaVar.e.k(iqcVar.collection_id, dmcVar);
                    u41.b0(loaVar.a).R(dmcVar.gift.getDocument(), nm.X2(ki6.a0(null, null, 2131749914, c3b.s1(dmcVar.gift), iqcVar.title))).j();
                } else {
                    e5b e5bVar = loaVar.e;
                    int i = iqcVar.collection_id;
                    e5bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dmcVar);
                    e5bVar.a(i, arrayList);
                    u41.b0(loaVar.a).R(dmcVar.gift.getDocument(), nm.X2(ki6.a0(null, null, 2131750273, c3b.s1(dmcVar.gift), iqcVar.title))).j();
                }
                g16Var.v();
                loaVar.r();
                break;
        }
    }
}
