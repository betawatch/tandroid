// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j4e {
    public static final j4e d = new j4e(new i4e[0]);
    public static final String e;
    public final int a;
    public final up9 b;
    public int c;

    static {
        String str = ufe.a;
        e = "0";
    }

    public j4e(i4e... i4eVarArr) {
        up9 r = r06.r(i4eVarArr);
        this.b = r;
        this.a = i4eVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((i4e) r.get(i)).equals(r.get(i3))) {
                    flf.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final i4e a(int i) {
        return (i4e) this.b.get(i);
    }

    public final int b(i4e i4eVar) {
        int indexOf = this.b.indexOf(i4eVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j4e.class != obj.getClass()) {
            return false;
        }
        j4e j4eVar = (j4e) obj;
        return this.a == j4eVar.a && this.b.equals(j4eVar.b);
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
