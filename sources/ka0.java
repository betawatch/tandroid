// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        irb.b(zu2.m("Missing required properties:", sb));
        return null;
    }
}
