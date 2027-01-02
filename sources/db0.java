// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class db0 {
    public fb0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final eb0 a() {
        fb0 fb0Var;
        String str;
        String str2;
        if (this.e == 1 && (fb0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new eb0(fb0Var, str, str2, this.d);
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
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }
}
