// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ca6 implements Comparable {
    public final Object a;
    public int b;
    public final dic c;
    public final dic d;
    public final eic e;
    public final dic f;
    public boolean h = false;

    public ca6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new dic(z ? 1.0f : 0.0f);
        this.c = new dic(i);
        this.e = new eic();
        this.f = new dic(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof eic) {
            ((eic) obj).c(z);
        }
    }

    public final RectF b() {
        eic eicVar = this.e;
        RectF rectF = eicVar.e;
        rectF.set(eicVar.a.a, eicVar.b.a, eicVar.c.a, eicVar.d.a);
        return rectF;
    }

    public final float c() {
        return aze.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ca6) obj).b);
    }
}
