// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nxc {
    public float a;
    public float b;
    public float c;

    public nxc(float f) {
        d(f);
    }

    public final boolean a(float f) {
        float f2 = this.b;
        float z = pl4.z(this.c, f2, f, f2);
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
