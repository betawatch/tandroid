// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qsh extends bth {
    public final String a;

    public qsh(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bth bthVar = (bth) obj;
        int zza = bthVar.zza();
        int c = bth.c((byte) 96);
        if (c != zza) {
            return c - bthVar.zza();
        }
        String str = ((qsh) bthVar).a;
        int length = str.length();
        String str2 = this.a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qsh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qsh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bth.c((byte) 96)), this.a});
    }

    public final String toString() {
        return c50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // bth
    public final int zza() {
        return bth.c((byte) 96);
    }
}
