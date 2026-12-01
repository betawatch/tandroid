// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class c90 {
    public long a;
    public String b;
    public f90 c;
    public p90 d;
    public q90 e;
    public u90 f;
    public byte g;

    public final d90 a() {
        String str;
        f90 f90Var;
        p90 p90Var;
        if (this.g == 1 && (str = this.b) != null && (f90Var = this.c) != null && (p90Var = this.d) != null) {
            return new d90(this.a, str, f90Var, p90Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.g & 1) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        rmb.g(et2.n("Missing required properties:", sb));
        return null;
    }
}
