// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e96 implements Comparable {
    public final Object a;
    public int b;
    public final ygc c;
    public final ygc d;
    public final zgc e;
    public final ygc f;
    public boolean h = false;

    public e96(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new ygc(z ? 1.0f : 0.0f);
        this.c = new ygc(i);
        this.e = new zgc();
        this.f = new ygc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof zgc) {
            ((zgc) obj).c(z);
        }
    }

    public final RectF b() {
        zgc zgcVar = this.e;
        RectF rectF = zgcVar.e;
        rectF.set(zgcVar.a.a, zgcVar.b.a, zgcVar.c.a, zgcVar.d.a);
        return rectF;
    }

    public final float c() {
        return xxe.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((e96) obj).b);
    }
}
