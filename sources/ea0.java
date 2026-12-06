// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ea0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final fa0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new fa0(str, this.e, this.c, this.a, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.b == null) {
            sb.append(" symbol");
        }
        if ((this.f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f & 4) == 0) {
            sb.append(" importance");
        }
        fpb.c(gu2.n("Missing required properties:", sb));
        return null;
    }
}
