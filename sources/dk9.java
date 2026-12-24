// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dk9 {
    public pk9 a;
    public pk9 b;
    public ff6 c;
    public vb4[] d;
    public boolean e;
    public short f;

    public final xq4 a() {
        raf.a("Must set register function", this.a != null);
        raf.a("Must set unregister function", this.b != null);
        raf.a("Must set holder", this.c != null);
        df6 df6Var = this.c.b;
        raf.i(df6Var, "Key must not be null");
        return new xq4((Object) new lld(this, this.c, this.d, this.e, this.f), (Object) new awb(this, df6Var, (byte) 7), (byte) 22);
    }
}
