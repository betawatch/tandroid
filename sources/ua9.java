// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ua9 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public final TLRPC.Document f;
    public pib g;
    public RadialGradient i;
    public Paint j;
    public o55 k;
    public rn l;
    public io m;
    public final t71 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public r99 v;
    public t99 w;
    public u99 x;
    public boolean y;
    public final /* synthetic */ wa9 z;
    public int h = -1;
    public final RectF n = new RectF();

    public ua9(wa9 wa9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.z = wa9Var;
        this.o = new t71(wa9Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        this.c = document == null ? 0L : document.id;
        this.d = ((TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        this.f = stargiftattributepattern == null ? null : stargiftattributepattern.document;
        this.g = new pib(1, 6);
        float M = cn.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}
