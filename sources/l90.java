// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class l90 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final m90 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new m90(str, this.e, this.c, this.a, this.d);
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
        rmb.g(et2.n("Missing required properties:", sb));
        return null;
    }
}
