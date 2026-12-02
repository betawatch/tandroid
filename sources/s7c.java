// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class s7c {
    public static final s7c d = new s7c(new r7c[0]);
    public static final String e;
    public final int a;
    public final te9 b;
    public int c;

    static {
        String str = hic.a;
        e = "0";
    }

    public s7c(r7c... r7cVarArr) {
        te9 r = js5.r(r7cVarArr);
        this.b = r;
        this.a = r7cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((r7c) r.get(i)).equals(r.get(i3))) {
                    bmd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final r7c a(int i) {
        return (r7c) this.b.get(i);
    }

    public final int b(r7c r7cVar) {
        int indexOf = this.b.indexOf(r7cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s7c.class != obj.getClass()) {
            return false;
        }
        s7c s7cVar = (s7c) obj;
        return this.a == s7cVar.a && this.b.equals(s7cVar.b);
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
