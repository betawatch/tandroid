// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ca6 implements Comparable {
    public final Object a;
    public int b;
    public final gic c;
    public final gic d;
    public final hic e;
    public final gic f;
    public boolean h = false;

    public ca6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new gic(z ? 1.0f : 0.0f);
        this.c = new gic(i);
        this.e = new hic();
        this.f = new gic(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof hic) {
            ((hic) obj).c(z);
        }
    }

    public final RectF b() {
        hic hicVar = this.e;
        RectF rectF = hicVar.e;
        rectF.set(hicVar.a.a, hicVar.b.a, hicVar.c.a, hicVar.d.a);
        return rectF;
    }

    public final float c() {
        return bze.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ca6) obj).b);
    }
}
