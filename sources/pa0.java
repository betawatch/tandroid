// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pa0 {
    public ra0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final qa0 a() {
        ra0 ra0Var;
        String str;
        String str2;
        if (this.e == 1 && (ra0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new qa0(ra0Var, str, str2, this.d);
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
        xpb.d(ku2.n("Missing required properties:", sb));
        return null;
    }
}
