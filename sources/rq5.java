// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public rq5(float f, int i, String str, String str2) {
        int i2 = gpe.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rq5)) {
            return false;
        }
        rq5 rq5Var = (rq5) obj;
        return o3f.a(this.a, rq5Var.a) && Float.compare(this.b, rq5Var.b) == 0 && this.c == rq5Var.c && o3f.a(this.d, rq5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        g0e g0eVar = new g0e(rq5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        ou9 ou9Var = new ou9(b, z);
        ((ou9) g0eVar.d).d = ou9Var;
        g0eVar.d = ou9Var;
        ou9Var.c = this.a;
        ou9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        kod kodVar = new kod(b, z);
        ((ou9) g0eVar.d).d = kodVar;
        g0eVar.d = kodVar;
        kodVar.c = valueOf;
        kodVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        kod kodVar2 = new kod(b, z);
        ((ou9) g0eVar.d).d = kodVar2;
        kodVar2.c = valueOf2;
        kodVar2.b = "index";
        ou9 ou9Var2 = new ou9(b, z);
        kodVar2.d = ou9Var2;
        g0eVar.d = ou9Var2;
        ou9Var2.c = this.d;
        ou9Var2.b = "mid";
        return g0eVar.toString();
    }
}
