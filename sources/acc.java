// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class acc {
    public static final acc d = new acc(new zbc[0]);
    public static final String e;
    public final int a;
    public final ii9 b;
    public int c;

    static {
        String str = nmc.a;
        e = "0";
    }

    public acc(zbc... zbcVarArr) {
        ii9 r = yu5.r(zbcVarArr);
        this.b = r;
        this.a = zbcVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((zbc) r.get(i)).equals(r.get(i3))) {
                    jqd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final zbc a(int i) {
        return (zbc) this.b.get(i);
    }

    public final int b(zbc zbcVar) {
        int indexOf = this.b.indexOf(zbcVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || acc.class != obj.getClass()) {
            return false;
        }
        acc accVar = (acc) obj;
        return this.a == accVar.a && this.b.equals(accVar.b);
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
