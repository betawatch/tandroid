// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qq9 {
    public cr9 a;
    public cr9 b;
    public al6 c;
    public ig4[] d;
    public boolean e;
    public short f;

    public final us4 a() {
        boolean z = false;
        g4h.a("Must set register function", this.a != null);
        g4h.a("Must set unregister function", this.b != null);
        g4h.a("Must set holder", this.c != null);
        yk6 yk6Var = this.c.b;
        g4h.i(yk6Var, "Key must not be null");
        return new us4(new hef(this, this.c, this.d, this.e, this.f), new x5b(this, yk6Var, z, (byte) 11), (byte) 24);
    }
}
