// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ge4 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final ee4 f;
    public String g;
    public String h;
    public Integer i;
    public final int j;
    public long k;
    public int l;

    public ge4(long j, long j2, int i, String str, String str2, String str3, ee4 ee4Var, int i2, long j3) {
        this.a = j;
        this.b = j2;
        this.d = i;
        this.g = str;
        this.h = str2;
        this.e = str3;
        this.f = ee4Var;
        this.j = i2;
        this.c = j3;
    }

    public static ge4 a(String str) {
        ee4 ee4Var;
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
            ee4Var = null;
        } else {
            int parseInt2 = Integer.parseInt(split[7]);
            String str6 = split[8];
            if (str6.equals("null")) {
                str6 = null;
            }
            ee4Var = new ee4(valueOf, parseInt2, str6);
        }
        ge4 ge4Var = new ge4(parseLong, parseLong2, parseInt, str2, str4, str5, ee4Var, Integer.parseInt(split[10]), Long.parseLong(split[11]));
        ge4Var.i = split[9].equals("null") ? null : Integer.valueOf(split[9]);
        ge4Var.k = Long.parseLong(split[12]);
        ge4Var.l = Integer.parseInt(split[13]);
        return ge4Var;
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
        ee4 ee4Var = this.f;
        if (ee4Var == null) {
            str = "null\t0\tnull";
        } else {
            str = ee4Var.a + "\t" + ee4Var.b + "\t" + ee4Var.c;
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
