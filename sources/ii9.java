// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ii9 {
    public ui9 a;
    public ui9 b;
    public te6 c;
    public yb4[] d;
    public boolean e;
    public short f;

    public final rq4 a() {
        boolean z = false;
        n7f.a("Must set register function", this.a != null);
        n7f.a("Must set unregister function", this.b != null);
        n7f.a("Must set holder", this.c != null);
        re6 re6Var = this.c.b;
        n7f.i(re6Var, "Key must not be null");
        return new rq4(new bid(this, this.c, this.d, this.e, this.f), new hza(this, re6Var, z, (byte) 10), (byte) 20);
    }
}
