// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aqe {
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;

    static {
        String str = lbf.a;
        g = "0";
        h = "1";
        i = "2";
        j = "3";
        k = "4";
        l = "5";
        m = "6";
    }

    public aqe() {
        fa faVar = fa.c;
    }

    public final long a(int i2, int i3) {
        da a = fa.c.a(i2);
        if (a.a != -1) {
            return a.e[i3];
        }
        return -9223372036854775807L;
    }

    public final int b(long j2) {
        da a;
        int i2;
        fa faVar = fa.c;
        long j3 = this.d;
        int i3 = faVar.a;
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i4 = 0;
            while (i4 < i3) {
                faVar.a(i4).getClass();
                faVar.a(i4).getClass();
                if (0 > j2 && ((i2 = (a = faVar.a(i4)).a) == -1 || a.a(-1) < i2)) {
                    break;
                }
                i4++;
            }
            if (i4 < i3) {
                if (j3 != -9223372036854775807L) {
                    faVar.a(i4).getClass();
                    if (0 <= j3) {
                    }
                }
                return i4;
            }
        }
        return -1;
    }

    public final int c(long j2) {
        int i2;
        fa faVar = fa.c;
        int i3 = faVar.a;
        int i4 = i3 - 1;
        if (i4 == i3 - 1) {
            faVar.a(i4).getClass();
        }
        while (i4 >= 0 && j2 != Long.MIN_VALUE) {
            faVar.a(i4).getClass();
            if (j2 >= 0) {
                break;
            }
            i4--;
        }
        if (i4 >= 0) {
            da a = faVar.a(i4);
            int i5 = a.a;
            if (i5 != -1) {
                while (i2 < i5) {
                    int i6 = a.d[i2];
                    i2 = (i6 == 0 || i6 == 1) ? 0 : i2 + 1;
                }
            }
            return i4;
        }
        return -1;
    }

    public final long d(int i2) {
        fa.c.a(i2).getClass();
        return 0L;
    }

    public final int e(int i2) {
        return fa.c.a(i2).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !aqe.class.equals(obj.getClass())) {
            return false;
        }
        aqe aqeVar = (aqe) obj;
        if (!Objects.equals(this.a, aqeVar.a) || !Objects.equals(this.b, aqeVar.b) || this.c != aqeVar.c || this.d != aqeVar.d || this.e != aqeVar.e || this.f != aqeVar.f) {
            return false;
        }
        fa faVar = fa.c;
        return faVar.equals(faVar);
    }

    public final boolean f(int i2) {
        fa faVar = fa.c;
        int i3 = faVar.a;
        if (i2 != i3 - 1 || i2 != i3 - 1) {
            return false;
        }
        faVar.a(i2).getClass();
        return false;
    }

    public final boolean g(int i2) {
        fa.c.a(i2).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i2, long j2, long j3, boolean z) {
        fa faVar = fa.c;
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j2;
        this.e = j3;
        this.f = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (ex7.t3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j2 = this.d;
        int i2 = (hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        return fa.c.hashCode() + ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
