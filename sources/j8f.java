// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j8f {
    public static final j8f d = new j8f(new i8f[0]);
    public static final String e;
    public final int a;
    public final wd9 b;
    public int c;

    static {
        String str = pjf.a;
        e = "0";
    }

    public j8f(i8f... i8fVarArr) {
        wd9 r = vr5.r(i8fVarArr);
        this.b = r;
        this.a = i8fVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((i8f) r.get(i)).equals(r.get(i3))) {
                    log.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final i8f a(int i) {
        return (i8f) this.b.get(i);
    }

    public final int b(i8f i8fVar) {
        int indexOf = this.b.indexOf(i8fVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j8f.class != obj.getClass()) {
            return false;
        }
        j8f j8fVar = (j8f) obj;
        return this.a == j8fVar.a && this.b.equals(j8fVar.b);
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
