// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp1 implements dqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // dqc
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj3;
                View view = (View) obj2;
                zv1Var.l6((URLSpan) obj, false, zv1Var.w5, view instanceof yd2 ? (yd2) view : null);
                return Boolean.TRUE;
            case 1:
                return pr8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                o6b o6bVar = (o6b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((cqc) obj2).a(starGift);
                n5b n5bVar = o6bVar.W1.N;
                for (l5b l5bVar : n5bVar.n) {
                    if (l5bVar != null) {
                        TL_stars.StarGift starGift2 = l5bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            l5bVar.c(true);
                        }
                    }
                }
                return new dv7((Object) o6bVar, (Object) starGift, (Object) new co9(n5bVar, starGift, (byte) 19), (byte) 9);
        }
    }
}
