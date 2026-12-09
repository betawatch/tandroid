// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rc6 implements Comparable {
    public final Object a;
    public int b;
    public final rlc c;
    public final rlc d;
    public final slc e;
    public final rlc f;
    public boolean h = false;

    public rc6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new rlc(z ? 1.0f : 0.0f);
        this.c = new rlc(i);
        this.e = new slc();
        this.f = new rlc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof slc) {
            ((slc) obj).c(z);
        }
    }

    public final RectF b() {
        slc slcVar = this.e;
        RectF rectF = slcVar.e;
        rectF.set(slcVar.a.a, slcVar.b.a, slcVar.c.a, slcVar.d.a);
        return rectF;
    }

    public final float c() {
        return r2f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((rc6) obj).b);
    }
}
