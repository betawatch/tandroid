// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar1 implements rhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ar1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rhe
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj3;
                View view = (View) obj2;
                rx1Var.t6((URLSpan) obj, false, rx1Var.A5, view instanceof wf2 ? (wf2) view : null);
                return Boolean.TRUE;
            case 1:
                return yx8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                geb gebVar = (geb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((qhe) obj2).a(starGift);
                fdb fdbVar = gebVar.Z1.Q;
                for (ddb ddbVar : fdbVar.n) {
                    if (ddbVar != null) {
                        TL_stars.StarGift starGift2 = ddbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            ddbVar.c(true);
                        }
                    }
                }
                return new mn7((Object) gebVar, (Object) starGift, (Object) new pu9(fdbVar, starGift, (byte) 19), (byte) 10);
        }
    }
}
