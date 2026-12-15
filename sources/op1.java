// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements rmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ op1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rmc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                View view = (View) obj2;
                gw1Var.l6((URLSpan) obj, false, gw1Var.v5, view instanceof yd2 ? (yd2) view : null);
                return Boolean.TRUE;
            case 1:
                return tp8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((qmc) obj2).a(starGift);
                n3b n3bVar = ((p4b) obj3).W1.N;
                for (l3b l3bVar : n3bVar.n) {
                    if (l3bVar != null) {
                        TL_stars.StarGift starGift2 = l3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            l3bVar.c(true);
                        }
                    }
                }
                return new qo9(n3bVar, starGift, (byte) 14);
        }
    }
}
