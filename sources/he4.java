// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class he4 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final fe4 f;
    public String g;
    public String h;
    public Integer i;
    public final int j;
    public long k;
    public int l;

    public he4(long j, long j2, int i, String str, String str2, String str3, fe4 fe4Var, int i2, long j3) {
        this.a = j;
        this.b = j2;
        this.d = i;
        this.g = str;
        this.h = str2;
        this.e = str3;
        this.f = fe4Var;
        this.j = i2;
        this.c = j3;
    }

    public static he4 a(String str) {
        fe4 fe4Var;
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
            fe4Var = null;
        } else {
            int parseInt2 = Integer.parseInt(split[7]);
            String str6 = split[8];
            if (str6.equals("null")) {
                str6 = null;
            }
            fe4Var = new fe4(valueOf, parseInt2, str6);
        }
        he4 he4Var = new he4(parseLong, parseLong2, parseInt, str2, str4, str5, fe4Var, Integer.parseInt(split[10]), Long.parseLong(split[11]));
        he4Var.i = split[9].equals("null") ? null : Integer.valueOf(split[9]);
        he4Var.k = Long.parseLong(split[12]);
        he4Var.l = Integer.parseInt(split[13]);
        return he4Var;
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
        fe4 fe4Var = this.f;
        if (fe4Var == null) {
            str = "null\t0\tnull";
        } else {
            str = fe4Var.a + "\t" + fe4Var.b + "\t" + fe4Var.c;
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
        sb.append(this.h != null ? o40.l(new StringBuilder("("), this.h, ")") : "");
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
