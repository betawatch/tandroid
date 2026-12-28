// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u29 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public final TLRPC.Document f;
    public d8b g;
    public RadialGradient i;
    public Paint j;
    public k15 k;
    public cn l;
    public sn m;
    public final l61 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public t19 v;
    public v19 w;
    public w19 x;
    public boolean y;
    public final /* synthetic */ w29 z;
    public int h = -1;
    public final RectF n = new RectF();

    public u29(w29 w29Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.z = w29Var;
        this.o = new l61(w29Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        this.c = document == null ? 0L : document.id;
        this.d = ((rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        xpc xpcVar = (xpc) o5b.i(tL_starGiftUnique.attributes, xpc.class);
        this.f = xpcVar == null ? null : xpcVar.document;
        this.g = new d8b(1, 6);
        float M = nm.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}
