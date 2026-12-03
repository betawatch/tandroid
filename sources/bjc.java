// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bjc {
    public float a;
    public float b;
    public float c;

    public bjc(float f) {
        d(f);
    }

    public final boolean a(float f) {
        float f2 = this.b;
        float z = en4.z(this.c, f2, f, f2);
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
