// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements dnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ op1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // dnc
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
                return zp8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((cnc) obj2).a(starGift);
                t3b t3bVar = ((v4b) obj3).W1.N;
                for (r3b r3bVar : t3bVar.n) {
                    if (r3bVar != null) {
                        TL_stars.StarGift starGift2 = r3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            r3bVar.c(true);
                        }
                    }
                }
                return new wo9(t3bVar, starGift, (byte) 14);
        }
    }
}
