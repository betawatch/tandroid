// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gi9 {
    public si9 a;
    public si9 b;
    public re6 c;
    public yb4[] d;
    public boolean e;
    public short f;

    public final rq4 a() {
        boolean z = false;
        l7f.a("Must set register function", this.a != null);
        l7f.a("Must set unregister function", this.b != null);
        l7f.a("Must set holder", this.c != null);
        pe6 pe6Var = this.c.b;
        l7f.i(pe6Var, "Key must not be null");
        return new rq4(new zhd(this, this.c, this.d, this.e, this.f), new fza(this, pe6Var, z, (byte) 10), (byte) 20);
    }
}
