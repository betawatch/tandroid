// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class r7c {
    public static final r7c d = new r7c(new q7c[0]);
    public static final String e;
    public final int a;
    public final se9 b;
    public int c;

    static {
        String str = gic.a;
        e = "0";
    }

    public r7c(q7c... q7cVarArr) {
        se9 r = is5.r(q7cVarArr);
        this.b = r;
        this.a = q7cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((q7c) r.get(i)).equals(r.get(i3))) {
                    amd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final q7c a(int i) {
        return (q7c) this.b.get(i);
    }

    public final int b(q7c q7cVar) {
        int indexOf = this.b.indexOf(q7cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r7c.class != obj.getClass()) {
            return false;
        }
        r7c r7cVar = (r7c) obj;
        return this.a == r7cVar.a && this.b.equals(r7cVar.b);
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
