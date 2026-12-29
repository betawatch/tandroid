// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m49 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public final TLRPC.Document f;
    public w9b g;
    public RadialGradient i;
    public Paint j;
    public l15 k;
    public cn l;
    public sn m;
    public final m61 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public k39 v;
    public m39 w;
    public n39 x;
    public boolean y;
    public final /* synthetic */ o49 z;
    public int h = -1;
    public final RectF n = new RectF();

    public m49(o49 o49Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.z = o49Var;
        this.o = new m61(o49Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        this.c = document == null ? 0L : document.id;
        this.d = ((jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        psc pscVar = (psc) h7b.i(tL_starGiftUnique.attributes, psc.class);
        this.f = pscVar == null ? null : pscVar.document;
        this.g = new w9b(1, 6);
        float M = nm.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}
