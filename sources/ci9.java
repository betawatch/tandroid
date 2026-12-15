// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ci9 {
    public oi9 a;
    public oi9 b;
    public oe6 c;
    public vb4[] d;
    public boolean e;
    public short f;

    public final oq4 a() {
        boolean z = false;
        z6f.a("Must set register function", this.a != null);
        z6f.a("Must set unregister function", this.b != null);
        z6f.a("Must set holder", this.c != null);
        me6 me6Var = this.c.b;
        z6f.i(me6Var, "Key must not be null");
        return new oq4(new ohd(this, this.c, this.d, this.e, this.f), new jgc(this, me6Var, z, (byte) 8), (byte) 20);
    }
}
