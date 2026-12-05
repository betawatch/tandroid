// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hb6 implements Comparable {
    public final Object a;
    public int b;
    public final qkc c;
    public final qkc d;
    public final rkc e;
    public final qkc f;
    public boolean h = false;

    public hb6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new qkc(z ? 1.0f : 0.0f);
        this.c = new qkc(i);
        this.e = new rkc();
        this.f = new qkc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof rkc) {
            ((rkc) obj).c(z);
        }
    }

    public final RectF b() {
        rkc rkcVar = this.e;
        RectF rectF = rkcVar.e;
        rectF.set(rkcVar.a.a, rkcVar.b.a, rkcVar.c.a, rkcVar.d.a);
        return rectF;
    }

    public final float c() {
        return p1f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((hb6) obj).b);
    }
}
