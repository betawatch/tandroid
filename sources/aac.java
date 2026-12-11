// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class aac {
    public static final aac d = new aac(new z9c[0]);
    public static final String e;
    public final int a;
    public final dh9 b;
    public int c;

    static {
        String str = nkc.a;
        e = "0";
    }

    public aac(z9c... z9cVarArr) {
        dh9 r = bu5.r(z9cVarArr);
        this.b = r;
        this.a = z9cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((z9c) r.get(i)).equals(r.get(i3))) {
                    hod.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final z9c a(int i) {
        return (z9c) this.b.get(i);
    }

    public final int b(z9c z9cVar) {
        int indexOf = this.b.indexOf(z9cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aac.class != obj.getClass()) {
            return false;
        }
        aac aacVar = (aac) obj;
        return this.a == aacVar.a && this.b.equals(aacVar.b);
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
