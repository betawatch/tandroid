// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dk9 {
    public pk9 a;
    public pk9 b;
    public ff6 c;
    public vb4[] d;
    public boolean e;
    public short f;

    public final xq4 a() {
        saf.a("Must set register function", this.a != null);
        saf.a("Must set unregister function", this.b != null);
        saf.a("Must set holder", this.c != null);
        df6 df6Var = this.c.b;
        saf.i(df6Var, "Key must not be null");
        return new xq4((Object) new lld(this, this.c, this.d, this.e, this.f), (Object) new awb(this, df6Var, (byte) 7), (byte) 22);
    }
}
