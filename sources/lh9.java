// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lh9 {
    public xh9 a;
    public xh9 b;
    public ve6 c;
    public sc4[] d;
    public boolean e;
    public short f;

    public final dy3 a() {
        dvh.a("Must set register function", this.a != null);
        dvh.a("Must set unregister function", this.b != null);
        dvh.a("Must set holder", this.c != null);
        te6 te6Var = this.c.b;
        dvh.i(te6Var, "Key must not be null");
        return new dy3((Object) new r4g(this, this.c, this.d, this.e, this.f), (Object) new ck9(this, te6Var, (byte) 17), (byte) 29);
    }
}
