// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class inc {
    public float a;
    public float b;
    public float c;

    public inc(float f) {
        d(f);
    }

    public final boolean a(float f) {
        float f2 = this.b;
        float z = io4.z(this.c, f2, f, f2);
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
