// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qe9 {
    public cf9 a;
    public cf9 b;
    public yb6 c;
    public bb4[] d;
    public boolean e;
    public short f;

    public final tp4 a() {
        v2f.a("Must set register function", this.a != null);
        v2f.a("Must set unregister function", this.b != null);
        v2f.a("Must set holder", this.c != null);
        wb6 wb6Var = this.c.b;
        v2f.i(wb6Var, "Key must not be null");
        return new tp4((Object) new qdd(this, this.c, this.d, this.e, this.f), (Object) new jpb(this, wb6Var, (byte) 7), (byte) 22);
    }
}
