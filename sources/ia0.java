// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ia0 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public ka0 g;
    public jb0 h;
    public ib0 i;
    public na0 j;
    public List k;
    public int l;
    public byte m;

    public final ja0 a() {
        String str;
        String str2;
        ka0 ka0Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (ka0Var = this.g) != null) {
            return new ja0(str, str2, this.c, this.d, this.e, this.f, ka0Var, this.h, this.i, this.j, this.k, this.l);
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
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }
}
