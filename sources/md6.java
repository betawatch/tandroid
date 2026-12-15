// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class md6 implements Comparable {
    public final Object a;
    public int b;
    public final bnc c;
    public final bnc d;
    public final cnc e;
    public final bnc f;
    public boolean h = false;

    public md6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new bnc(z ? 1.0f : 0.0f);
        this.c = new bnc(i);
        this.e = new cnc();
        this.f = new bnc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof cnc) {
            ((cnc) obj).c(z);
        }
    }

    public final RectF b() {
        cnc cncVar = this.e;
        RectF rectF = cncVar.e;
        rectF.set(cncVar.a.a, cncVar.b.a, cncVar.c.a, cncVar.d.a);
        return rectF;
    }

    public final float c() {
        return c4f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((md6) obj).b);
    }
}
