// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class smc {
    public static final smc d = new smc(new rmc[0]);
    public static final String e;
    public final int a;
    public final zq9 b;
    public int c;

    static {
        String str = ayc.a;
        e = "0";
    }

    public smc(rmc... rmcVarArr) {
        zq9 r = b16.r(rmcVarArr);
        this.b = r;
        this.a = rmcVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((rmc) r.get(i)).equals(r.get(i3))) {
                    j3e.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final rmc a(int i) {
        return (rmc) this.b.get(i);
    }

    public final int b(rmc rmcVar) {
        int indexOf = this.b.indexOf(rmcVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || smc.class != obj.getClass()) {
            return false;
        }
        smc smcVar = (smc) obj;
        return this.a == smcVar.a && this.b.equals(smcVar.b);
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int hashCode = this.b.hashCode();
        this.c = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.b.toString();
    }
}
