// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qa9 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public final TLRPC.Document f;
    public iib g;
    public RadialGradient i;
    public Paint j;
    public k55 k;
    public pn l;
    public go m;
    public final o71 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public n99 v;
    public p99 w;
    public q99 x;
    public boolean y;
    public final /* synthetic */ sa9 z;
    public int h = -1;
    public final RectF n = new RectF();

    public qa9(sa9 sa9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.z = sa9Var;
        this.o = new o71(sa9Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        this.c = document == null ? 0L : document.id;
        this.d = ((TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        this.f = stargiftattributepattern == null ? null : stargiftattributepattern.document;
        this.g = new iib(1, 6);
        float M = an.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}
