// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public r10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final s10 a() {
        if (this.a || !(this.b || this.c)) {
            return new s10(this);
        }
        prb.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ r10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
