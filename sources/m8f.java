// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m8f {
    public static final m8f d = new m8f(new l8f[0]);
    public static final String e;
    public final int a;
    public final da9 b;
    public int c;

    static {
        String str = ojf.a;
        e = "0";
    }

    public m8f(l8f... l8fVarArr) {
        da9 r = xp5.r(l8fVarArr);
        this.b = r;
        this.a = l8fVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((l8f) r.get(i)).equals(r.get(i3))) {
                    dog.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final l8f a(int i) {
        return (l8f) this.b.get(i);
    }

    public final int b(l8f l8fVar) {
        int indexOf = this.b.indexOf(l8fVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m8f.class != obj.getClass()) {
            return false;
        }
        m8f m8fVar = (m8f) obj;
        return this.a == m8fVar.a && this.b.equals(m8fVar.b);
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
