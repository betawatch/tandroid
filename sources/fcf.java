// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fcf {
    public float a;
    public float b;
    public float c;

    public fcf(float f) {
        d(f);
    }

    public final boolean a(float f) {
        float f2 = this.b;
        float z = sh4.z(this.c, f2, f, f2);
        if (this.a == z) {
            return false;
        }
        this.a = z;
        return true;
    }

    public final boolean b(float f) {
        return this.c != f;
    }

    public final void c(boolean z) {
        if (!z) {
            this.b = this.a;
            return;
        }
        float f = this.c;
        this.a = f;
        this.b = f;
    }

    public final void d(float f) {
        this.b = f;
        this.c = f;
        this.a = f;
    }
}
