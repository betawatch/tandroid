// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ae9 {
    public me9 a;
    public me9 b;
    public eb6 c;
    public ga4[] d;
    public boolean e;
    public short f;

    public final zo4 a() {
        x1f.a("Must set register function", this.a != null);
        x1f.a("Must set unregister function", this.b != null);
        x1f.a("Must set holder", this.c != null);
        cb6 cb6Var = this.c.b;
        x1f.i(cb6Var, "Key must not be null");
        return new zo4((Object) new rcd(this, this.c, this.d, this.e, this.f), (Object) new xhb(this, cb6Var, (byte) 9), (byte) 22);
    }
}
