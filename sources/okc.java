// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class okc {
    public static final okc d = new okc(new nkc[0]);
    public static final String e;
    public final int a;
    public final hp9 b;
    public int c;

    static {
        String str = ovc.a;
        e = "0";
    }

    public okc(nkc... nkcVarArr) {
        hp9 r = uz5.r(nkcVarArr);
        this.b = r;
        this.a = nkcVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((nkc) r.get(i)).equals(r.get(i3))) {
                    v0e.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final nkc a(int i) {
        return (nkc) this.b.get(i);
    }

    public final int b(nkc nkcVar) {
        int indexOf = this.b.indexOf(nkcVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || okc.class != obj.getClass()) {
            return false;
        }
        okc okcVar = (okc) obj;
        return this.a == okcVar.a && this.b.equals(okcVar.b);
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
