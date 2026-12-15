// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t3b {
    public final byte a;
    public final byte b;
    public float c;

    /* JADX WARN: Multi-variable type inference failed */
    public t3b(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final float a(int i) {
        byte b = this.b;
        byte b2 = this.a;
        if (b == i) {
            if (b2 == i) {
                return 1.0f;
            }
            return this.c;
        }
        if (b2 == i) {
            return 1.0f - this.c;
        }
        return 0.0f;
    }

    public final boolean b(int i) {
        return this.a == i || this.b == i;
    }

    public final boolean c(int i) {
        return this.b == i;
    }

    public final boolean d(int i) {
        return this.b == i;
    }
}
