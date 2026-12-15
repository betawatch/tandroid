// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k39 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final int e;
    public final String f;
    public u9b g;
    public RadialGradient i;
    public Paint j;
    public Paint k;
    public qm l;
    public gn m;
    public final e61 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int h = -1;
    public final RectF n = new RectF();

    public k39(l39 l39Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.o = new e61(l39Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        this.c = document == null ? 0L : document.id;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.d = stargiftattributebackdrop.center_color | (-16777216);
        this.e = stargiftattributebackdrop.edge_color | (-16777216);
        this.f = tL_starGiftUnique.slug;
        this.g = new u9b(1, 6);
        float M = bm.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}
