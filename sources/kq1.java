// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq1 implements zvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // zvc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj3;
                View view = (View) obj2;
                zw1Var.s6((URLSpan) obj, false, zw1Var.y5, view instanceof bf2 ? (bf2) view : null);
                return Boolean.TRUE;
            case 1:
                return qw8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((yvc) obj2).a(starGift);
                obb obbVar = ((pcb) obj3).Z1.Q;
                for (mbb mbbVar : obbVar.n) {
                    if (mbbVar != null) {
                        TL_stars.StarGift starGift2 = mbbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            mbbVar.c(true);
                        }
                    }
                }
                return new tv9(obbVar, starGift, (byte) 14);
        }
    }
}
