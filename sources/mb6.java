// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mb6 implements Comparable {
    public final Object a;
    public int b;
    public final xkc c;
    public final xkc d;
    public final ykc e;
    public final xkc f;
    public boolean h = false;

    public mb6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new xkc(z ? 1.0f : 0.0f);
        this.c = new xkc(i);
        this.e = new ykc();
        this.f = new xkc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof ykc) {
            ((ykc) obj).c(z);
        }
    }

    public final RectF b() {
        ykc ykcVar = this.e;
        RectF rectF = ykcVar.e;
        rectF.set(ykcVar.a.a, ykcVar.b.a, ykcVar.c.a, ykcVar.d.a);
        return rectF;
    }

    public final float c() {
        return t1f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((mb6) obj).b);
    }
}
