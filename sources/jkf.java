// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jkf {
    public final RectF e = new RectF();
    public final ikf a = new ikf(0.0f);
    public final ikf b = new ikf(0.0f);
    public final ikf c = new ikf(0.0f);
    public final ikf d = new ikf(0.0f);

    public final boolean a(float f) {
        return this.d.a(f) || (this.c.a(f) || (this.b.a(f) || this.a.a(f)));
    }

    public final boolean b(float f, float f2, float f3, float f4) {
        return this.a.b(f) || this.b.b(f2) || this.c.b(f3) || this.d.b(f4);
    }

    public final void c(boolean z) {
        this.a.c(z);
        this.b.c(z);
        this.c.c(z);
        this.d.c(z);
    }

    public final void d(float f, float f2, float f3, float f4) {
        this.a.d(f);
        this.b.d(f2);
        this.c.d(f3);
        this.d.d(f4);
    }

    public final void e(float f, float f2, float f3, float f4) {
        this.a.c = f;
        this.b.c = f2;
        this.c.c = f3;
        this.d.c = f4;
    }
}
