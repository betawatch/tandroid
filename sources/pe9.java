// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pe9 {
    public bf9 a;
    public bf9 b;
    public xb6 c;
    public ab4[] d;
    public boolean e;
    public short f;

    public final sp4 a() {
        u2f.a("Must set register function", this.a != null);
        u2f.a("Must set unregister function", this.b != null);
        u2f.a("Must set holder", this.c != null);
        vb6 vb6Var = this.c.b;
        u2f.i(vb6Var, "Key must not be null");
        return new sp4((Object) new pdd(this, this.c, this.d, this.e, this.f), (Object) new ipb(this, vb6Var, (byte) 7), (byte) 22);
    }
}
