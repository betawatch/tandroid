// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nnc {
    public float a;
    public float b;
    public float c;

    public nnc(float f) {
        d(f);
    }

    public final boolean a(float f) {
        float f2 = this.b;
        float z = jo4.z(this.c, f2, f, f2);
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
