// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        vrb.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ r10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
