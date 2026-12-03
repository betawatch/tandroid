// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qe9 {
    public cf9 a;
    public cf9 b;
    public zb6 c;
    public bb4[] d;
    public boolean e;
    public short f;

    public final up4 a() {
        u2f.a("Must set register function", this.a != null);
        u2f.a("Must set unregister function", this.b != null);
        u2f.a("Must set holder", this.c != null);
        xb6 xb6Var = this.c.b;
        u2f.i(xb6Var, "Key must not be null");
        return new up4((Object) new pdd(this, this.c, this.d, this.e, this.f), (Object) new jpb(this, xb6Var, (byte) 7), (byte) 22);
    }
}
