// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g86 implements Comparable {
    public final Object a;
    public int b;
    public final ikf c;
    public final ikf d;
    public final jkf e;
    public final ikf f;
    public boolean h = false;

    public g86(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new ikf(z ? 1.0f : 0.0f);
        this.c = new ikf(i);
        this.e = new jkf();
        this.f = new ikf(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof jkf) {
            ((jkf) obj).c(z);
        }
    }

    public final RectF b() {
        jkf jkfVar = this.e;
        RectF rectF = jkfVar.e;
        rectF.set(jkfVar.a.a, jkfVar.b.a, jkfVar.c.a, jkfVar.d.a);
        return rectF;
    }

    public final float c() {
        return s3i.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((g86) obj).b);
    }
}
