// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ja0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final ka0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new ka0(str, this.e, this.c, this.a, this.d);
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
        bqb.d(lu2.n("Missing required properties:", sb));
        return null;
    }
}
