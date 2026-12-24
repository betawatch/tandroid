// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr1 implements lyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gr1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lyc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) obj3;
                View view = (View) obj2;
                yx1Var.s6((URLSpan) obj, false, yx1Var.z5, view instanceof eg2 ? (eg2) view : null);
                return Boolean.TRUE;
            case 1:
                return dy8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                meb mebVar = (meb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((kyc) obj2).a(starGift);
                ldb ldbVar = mebVar.Z1.Q;
                for (jdb jdbVar : ldbVar.n) {
                    if (jdbVar != null) {
                        TL_stars.StarGift starGift2 = jdbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            jdbVar.c(true);
                        }
                    }
                }
                return new n18((Object) mebVar, (Object) starGift, (Object) new vh9(ldbVar, starGift, (byte) 20), (byte) 9);
        }
    }
}
