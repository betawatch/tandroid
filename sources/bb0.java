// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bb0 {
    public db0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final cb0 a() {
        db0 db0Var;
        String str;
        String str2;
        if (this.e == 1 && (db0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new cb0(db0Var, str, str2, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.b == null) {
            sb.append(" parameterKey");
        }
        if (this.c == null) {
            sb.append(" parameterValue");
        }
        if ((this.e & 1) == 0) {
            sb.append(" templateVersion");
        }
        wzb.b(xv2.o("Missing required properties:", sb));
        return null;
    }
}
