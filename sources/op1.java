// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements anc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ op1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // anc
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
                return xp8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((zmc) obj2).a(starGift);
                r3b r3bVar = ((t4b) obj3).W1.N;
                for (p3b p3bVar : r3bVar.n) {
                    if (p3bVar != null) {
                        TL_stars.StarGift starGift2 = p3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            p3bVar.c(true);
                        }
                    }
                }
                return new uo9(r3bVar, starGift, (byte) 14);
        }
    }
}
