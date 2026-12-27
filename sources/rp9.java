// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rp9 {
    public dq9 a;
    public dq9 b;
    public yk6 c;
    public hg4[] d;
    public boolean e;
    public short f;

    public final ts4 a() {
        boolean z = false;
        t2h.a("Must set register function", this.a != null);
        t2h.a("Must set unregister function", this.b != null);
        t2h.a("Must set holder", this.c != null);
        wk6 wk6Var = this.c.b;
        t2h.i(wk6Var, "Key must not be null");
        return new ts4(new scf(this, this.c, this.d, this.e, this.f), new y4b(this, wk6Var, z, (byte) 11), (byte) 24);
    }
}
