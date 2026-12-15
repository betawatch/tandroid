// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ba0 {
    public long a;
    public String b;
    public ea0 c;
    public oa0 d;
    public pa0 e;
    public ta0 f;
    public byte g;

    public final ca0 a() {
        String str;
        ea0 ea0Var;
        oa0 oa0Var;
        if (this.g == 1 && (str = this.b) != null && (ea0Var = this.c) != null && (oa0Var = this.d) != null) {
            return new ca0(this.a, str, ea0Var, oa0Var, this.e, this.f);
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
        vrb.b(zu2.m("Missing required properties:", sb));
        return null;
    }
}
