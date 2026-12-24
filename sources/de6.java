// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class de6 implements Comparable {
    public final Object a;
    public int b;
    public final nqc c;
    public final nqc d;
    public final oqc e;
    public final nqc f;
    public boolean h = false;

    public de6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new nqc(z ? 1.0f : 0.0f);
        this.c = new nqc(i);
        this.e = new oqc();
        this.f = new nqc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof oqc) {
            ((oqc) obj).c(z);
        }
    }

    public final RectF b() {
        oqc oqcVar = this.e;
        RectF rectF = oqcVar.e;
        rectF.set(oqcVar.a.a, oqcVar.b.a, oqcVar.c.a, oqcVar.d.a);
        return rectF;
    }

    public final float c() {
        return u7f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((de6) obj).b);
    }
}
