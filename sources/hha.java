// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hha {
    public final kha a;
    public final kha b;

    public hha(kha khaVar, kha khaVar2) {
        this.a = khaVar;
        this.b = khaVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hha.class != obj.getClass()) {
            return false;
        }
        hha hhaVar = (hha) obj;
        return this.a.equals(hhaVar.a) && this.b.equals(hhaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        kha khaVar = this.a;
        sb.append(khaVar);
        kha khaVar2 = this.b;
        if (khaVar.equals(khaVar2)) {
            str = "";
        } else {
            str = ", " + khaVar2;
        }
        return y50.k(sb, str, "]");
    }
}
