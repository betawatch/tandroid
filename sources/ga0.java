// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ga0 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public ia0 g;
    public hb0 h;
    public gb0 i;
    public la0 j;
    public List k;
    public int l;
    public byte m;

    public final ha0 a() {
        String str;
        String str2;
        ia0 ia0Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (ia0Var = this.g) != null) {
            return new ha0(str, str2, this.c, this.d, this.e, this.f, ia0Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        wzb.b(xv2.o("Missing required properties:", sb));
        return null;
    }
}
