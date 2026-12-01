// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s3a {
    public final v3a a;
    public final v3a b;

    public s3a(v3a v3aVar, v3a v3aVar2) {
        this.a = v3aVar;
        this.b = v3aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s3a.class != obj.getClass()) {
            return false;
        }
        s3a s3aVar = (s3a) obj;
        return this.a.equals(s3aVar.a) && this.b.equals(s3aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        v3a v3aVar = this.a;
        sb.append(v3aVar);
        v3a v3aVar2 = this.b;
        if (v3aVar.equals(v3aVar2)) {
            str = "";
        } else {
            str = ", " + v3aVar2;
        }
        return m00.k(sb, str, "]");
    }
}
