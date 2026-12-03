// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ea0 {
    public ga0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final fa0 a() {
        ga0 ga0Var;
        String str;
        String str2;
        if (this.e == 1 && (ga0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new fa0(ga0Var, str, str2, this.d);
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
        jnb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}
