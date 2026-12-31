// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class td9 {
    public fe9 a;
    public fe9 b;
    public lb6 c;
    public sa4[] d;
    public boolean e;
    public short f;

    public final xc9 a() {
        boolean z = false;
        byte b = 1;
        z6i.a("Must set register function", this.a != null);
        z6i.a("Must set unregister function", this.b != null);
        z6i.a("Must set holder", this.c != null);
        jb6 jb6Var = this.c.b;
        z6i.i(jb6Var, "Key must not be null");
        return new xc9(new bgg(this, this.c, this.d, this.e, this.f), new xc9(this, jb6Var, z, (byte) 24), b);
    }
}
