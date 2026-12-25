// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class er1 implements dxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ er1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // dxc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                wx1 wx1Var = (wx1) obj3;
                View view = (View) obj2;
                wx1Var.s6((URLSpan) obj, false, wx1Var.z5, view instanceof dg2 ? (dg2) view : null);
                return Boolean.TRUE;
            case 1:
                return dx8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                ndb ndbVar = (ndb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((cxc) obj2).a(starGift);
                mcb mcbVar = ndbVar.Z1.Q;
                for (kcb kcbVar : mcbVar.n) {
                    if (kcbVar != null) {
                        TL_stars.StarGift starGift2 = kcbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            kcbVar.c(true);
                        }
                    }
                }
                return new z08((Object) ndbVar, (Object) starGift, (Object) new ut9(mcbVar, starGift, (byte) 19), (byte) 9);
        }
    }
}
