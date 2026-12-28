// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp1 implements e8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // e8f
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj3;
                View view = (View) obj2;
                yv1Var.t6((URLSpan) obj, false, yv1Var.A5, view instanceof od2 ? (od2) view : null);
                return Boolean.TRUE;
            case 1:
                return op8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                c3b c3bVar = (c3b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((d8f) obj2).a(starGift);
                b2b b2bVar = c3bVar.Z1.Q;
                for (z1b z1bVar : b2bVar.n) {
                    if (z1bVar != null) {
                        TL_stars.StarGift starGift2 = z1bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            z1bVar.c(true);
                        }
                    }
                }
                return new bg7((Object) c3bVar, (Object) starGift, (Object) new jl9(b2bVar, starGift, (byte) 19), (byte) 10);
        }
    }
}
