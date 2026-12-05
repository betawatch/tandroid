// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jd4 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final hd4 f;
    public String g;
    public String h;
    public Integer i;
    public final int j;
    public long k;
    public int l;

    public jd4(long j, long j2, int i, String str, String str2, String str3, hd4 hd4Var, int i2, long j3) {
        this.a = j;
        this.b = j2;
        this.d = i;
        this.g = str;
        this.h = str2;
        this.e = str3;
        this.f = hd4Var;
        this.j = i2;
        this.c = j3;
    }

    public static jd4 a(String str) {
        hd4 hd4Var;
        String[] split = str.split("\t");
        Long valueOf = split[6].equals("null") ? null : Long.valueOf(split[6]);
        long parseLong = Long.parseLong(split[0]);
        long parseLong2 = Long.parseLong(split[1]);
        int parseInt = Integer.parseInt(split[2]);
        String str2 = split[3];
        String str3 = split[4];
        String str4 = str3.equals("null") ? null : str3;
        String str5 = split[5];
        if (valueOf == null && split[8].equals("null")) {
            hd4Var = null;
        } else {
            int parseInt2 = Integer.parseInt(split[7]);
            String str6 = split[8];
            if (str6.equals("null")) {
                str6 = null;
            }
            hd4Var = new hd4(valueOf, parseInt2, str6);
        }
        jd4 jd4Var = new jd4(parseLong, parseLong2, parseInt, str2, str4, str5, hd4Var, Integer.parseInt(split[10]), Long.parseLong(split[11]));
        jd4Var.i = split[9].equals("null") ? null : Integer.valueOf(split[9]);
        jd4Var.k = Long.parseLong(split[12]);
        jd4Var.l = Integer.parseInt(split[13]);
        return jd4Var;
    }

    public final String b() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("\t");
        sb.append(this.b);
        sb.append("\t");
        sb.append(this.d);
        sb.append("\t");
        sb.append(this.g);
        sb.append("\t");
        sb.append(this.h);
        sb.append("\t");
        sb.append(this.e);
        sb.append("\t");
        hd4 hd4Var = this.f;
        if (hd4Var == null) {
            str = "null\t0\tnull";
        } else {
            str = hd4Var.a + "\t" + hd4Var.b + "\t" + hd4Var.c;
        }
        sb.append(str);
        sb.append("\t");
        sb.append(this.i);
        sb.append("\t");
        sb.append(this.j);
        sb.append("\t");
        sb.append(this.c);
        sb.append("\t");
        sb.append(this.k);
        sb.append("\t");
        sb.append(this.l);
        return sb.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.g);
        String str = "";
        sb.append(this.h != null ? a10.k(new StringBuilder("("), this.h, ")") : "");
        sb.append(" ");
        sb.append(-this.a);
        sb.append(":");
        sb.append(this.d);
        sb.append(" ");
        sb.append(this.e);
        sb.append(" ");
        Object obj = this.f;
        if (obj == null) {
            obj = "-#0 -";
        }
        sb.append(obj);
        if (this.i != null) {
            str = " " + this.i + "ms";
        }
        sb.append(str);
        return sb.toString();
    }
}
