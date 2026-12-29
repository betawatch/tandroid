// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp1 implements vbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vbf
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj3;
                View view = (View) obj2;
                yv1Var.t6((URLSpan) obj, false, yv1Var.A5, view instanceof pd2 ? (pd2) view : null);
                return Boolean.TRUE;
            case 1:
                return gr8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                v4b v4bVar = (v4b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((ubf) obj2).a(starGift);
                u3b u3bVar = v4bVar.Z1.Q;
                for (s3b s3bVar : u3bVar.n) {
                    if (s3bVar != null) {
                        TL_stars.StarGift starGift2 = s3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            s3bVar.c(true);
                        }
                    }
                }
                return new wy6((Object) v4bVar, (Object) starGift, (Object) new yn9(u3bVar, starGift, (byte) 18), (byte) 12);
        }
    }
}
