// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements ymc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ op1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ymc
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
                return wp8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((xmc) obj2).a(starGift);
                q3b q3bVar = ((s4b) obj3).W1.N;
                for (o3b o3bVar : q3bVar.n) {
                    if (o3bVar != null) {
                        TL_stars.StarGift starGift2 = o3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            o3bVar.c(true);
                        }
                    }
                }
                return new to9(q3bVar, starGift, (byte) 14);
        }
    }
}
