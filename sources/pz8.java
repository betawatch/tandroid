// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pz8 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public q5b f;
    public RadialGradient h;
    public Paint i;
    public dm j;
    public tm k;
    public final t51 m;
    public int g = -1;
    public final RectF l = new RectF();

    public pz8(qz8 qz8Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.m = new t51(qz8Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        this.c = document == null ? 0L : document.id;
        this.d = ((TL_stars.starGiftAttributeBackdrop) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        this.f = new q5b(1, 6);
        float M = ol.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.f.c.set(f, f, f2, f2);
    }
}
