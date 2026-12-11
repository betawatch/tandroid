// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ah9 {
    public mh9 a;
    public mh9 b;
    public sd6 c;
    public hb4[] d;
    public boolean e;
    public short f;

    public final bq4 a() {
        boolean z = false;
        f5f.a("Must set register function", this.a != null);
        f5f.a("Must set unregister function", this.b != null);
        f5f.a("Must set holder", this.c != null);
        qd6 qd6Var = this.c.b;
        f5f.i(qd6Var, "Key must not be null");
        return new bq4(new wfd(this, this.c, this.d, this.e, this.f), new sxa(this, qd6Var, z, (byte) 10), (byte) 20);
    }
}
