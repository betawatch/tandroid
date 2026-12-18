// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ep9 {
    public qp9 a;
    public qp9 b;
    public xj6 c;
    public lf4[] d;
    public boolean e;
    public short f;

    public final bb4 a() {
        boolean z = false;
        mif.a("Must set register function", this.a != null);
        mif.a("Must set unregister function", this.b != null);
        mif.a("Must set holder", this.c != null);
        vj6 vj6Var = this.c.b;
        mif.i(vj6Var, "Key must not be null");
        return new bb4(new osd(this, this.c, this.d, this.e, this.f), new hsa(this, vj6Var, z, (byte) 12), (byte) 25);
    }
}
