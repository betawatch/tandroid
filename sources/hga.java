// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hga {
    public final kga a;
    public final kga b;

    public hga(kga kgaVar, kga kgaVar2) {
        this.a = kgaVar;
        this.b = kgaVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hga.class != obj.getClass()) {
            return false;
        }
        hga hgaVar = (hga) obj;
        return this.a.equals(hgaVar.a) && this.b.equals(hgaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        kga kgaVar = this.a;
        sb.append(kgaVar);
        kga kgaVar2 = this.b;
        if (kgaVar.equals(kgaVar2)) {
            str = "";
        } else {
            str = ", " + kgaVar2;
        }
        return y50.k(sb, str, "]");
    }
}
