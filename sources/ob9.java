// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ob9 {
    public ac9 a;
    public ac9 b;
    public d96 c;
    public j94[] d;
    public boolean e;
    public short f;

    public final rn4 a() {
        boolean z = false;
        vye.a("Must set register function", this.a != null);
        vye.a("Must set unregister function", this.b != null);
        vye.a("Must set holder", this.c != null);
        b96 b96Var = this.c.b;
        vye.i(b96Var, "Key must not be null");
        return new rn4((Object) new v9d(this, this.c, this.d, this.e, this.f), (Object) new z9b(this, b96Var, z, (byte) 10), (byte) 23);
    }
}
