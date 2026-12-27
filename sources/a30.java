// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a30 {
    public boolean a;
    public boolean b;
    public boolean c;

    public a30() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final b30 a() {
        if (this.a || !(this.b || this.c)) {
            return new b30(this);
        }
        dld.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ a30(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
