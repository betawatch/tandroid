// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s5c {
    public static final s5c d = new s5c(new r5c[0]);
    public static final String e;
    public final int a;
    public final yc9 b;
    public int c;

    static {
        String str = egc.a;
        e = "0";
    }

    public s5c(r5c... r5cVarArr) {
        yc9 r = sq5.r(r5cVarArr);
        this.b = r;
        this.a = r5cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((r5c) r.get(i)).equals(r.get(i3))) {
                    xjd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final r5c a(int i) {
        return (r5c) this.b.get(i);
    }

    public final int b(r5c r5cVar) {
        int indexOf = this.b.indexOf(r5cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s5c.class != obj.getClass()) {
            return false;
        }
        s5c s5cVar = (s5c) obj;
        return this.a == s5cVar.a && this.b.equals(s5cVar.b);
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
