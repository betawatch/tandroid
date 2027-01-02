// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aa9 {
    public ma9 a;
    public ma9 b;
    public i96 c;
    public a94[] d;
    public boolean e;
    public short f;

    public final lq8 a() {
        boolean z = false;
        c7i.a("Must set register function", this.a != null);
        c7i.a("Must set unregister function", this.b != null);
        c7i.a("Must set holder", this.c != null);
        g96 g96Var = this.c.b;
        c7i.i(g96Var, "Key must not be null");
        return new lq8(new xfg(this, this.c, this.d, this.e, this.f), new lq8(this, g96Var, z, (byte) 26), (byte) 3);
    }
}
