// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fi9 {
    public ri9 a;
    public ri9 b;
    public qe6 c;
    public xb4[] d;
    public boolean e;
    public short f;

    public final qq4 a() {
        boolean z = false;
        j7f.a("Must set register function", this.a != null);
        j7f.a("Must set unregister function", this.b != null);
        j7f.a("Must set holder", this.c != null);
        oe6 oe6Var = this.c.b;
        j7f.i(oe6Var, "Key must not be null");
        return new qq4(new xhd(this, this.c, this.d, this.e, this.f), new eza(this, oe6Var, z, (byte) 10), (byte) 20);
    }
}
