// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fg9 {
    public rg9 a;
    public rg9 b;
    public oc6 c;
    public eb4[] d;
    public boolean e;
    public short f;

    public final xp4 a() {
        boolean z = false;
        r4f.a("Must set register function", this.a != null);
        r4f.a("Must set unregister function", this.b != null);
        r4f.a("Must set holder", this.c != null);
        mc6 mc6Var = this.c.b;
        r4f.i(mc6Var, "Key must not be null");
        return new xp4(new kfd(this, this.c, this.d, this.e, this.f), new cxa(this, mc6Var, z, (byte) 10), (byte) 20);
    }
}
