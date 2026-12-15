// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class od6 implements Comparable {
    public final Object a;
    public int b;
    public final inc c;
    public final inc d;
    public final jnc e;
    public final inc f;
    public boolean h = false;

    public od6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new inc(z ? 1.0f : 0.0f);
        this.c = new inc(i);
        this.e = new jnc();
        this.f = new inc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof jnc) {
            ((jnc) obj).c(z);
        }
    }

    public final RectF b() {
        jnc jncVar = this.e;
        RectF rectF = jncVar.e;
        rectF.set(jncVar.a.a, jncVar.b.a, jncVar.c.a, jncVar.d.a);
        return rectF;
    }

    public final float c() {
        return m4f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((od6) obj).b);
    }
}
