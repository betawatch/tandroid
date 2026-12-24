// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ek6 implements Comparable {
    public final Object a;
    public int b;
    public final vyc c;
    public final vyc d;
    public final wyc e;
    public final vyc f;
    public boolean h = false;

    public ek6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new vyc(z ? 1.0f : 0.0f);
        this.c = new vyc(i);
        this.e = new wyc();
        this.f = new vyc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof wyc) {
            ((wyc) obj).c(z);
        }
    }

    public final RectF b() {
        wyc wycVar = this.e;
        RectF rectF = wycVar.e;
        rectF.set(wycVar.a.a, wycVar.b.a, wycVar.c.a, wycVar.d.a);
        return rectF;
    }

    public final float c() {
        return qhf.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ek6) obj).b);
    }
}
