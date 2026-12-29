// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class db0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final eb0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new eb0(str, this.e, this.c, this.a, this.d);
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
        rfe.b(eu2.o("Missing required properties:", sb));
        return null;
    }
}
