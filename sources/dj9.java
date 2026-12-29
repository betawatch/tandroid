// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dj9 {
    public pj9 a;
    public pj9 b;
    public ze6 c;
    public tc4[] d;
    public boolean e;
    public short f;

    public final ey3 a() {
        ryh.a("Must set register function", this.a != null);
        ryh.a("Must set unregister function", this.b != null);
        ryh.a("Must set holder", this.c != null);
        xe6 xe6Var = this.c.b;
        ryh.i(xe6Var, "Key must not be null");
        return new ey3((Object) new l8g(this, this.c, this.d, this.e, this.f), (Object) new ul9(this, xe6Var, (byte) 17), (byte) 29);
    }
}
