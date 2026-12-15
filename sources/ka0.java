// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ka0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final la0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new la0(str, this.e, this.c, this.a, this.d);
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
        vrb.b(zu2.m("Missing required properties:", sb));
        return null;
    }
}
