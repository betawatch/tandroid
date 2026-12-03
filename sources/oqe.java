// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oqe extends zqe {
    public final String a;

    public oqe(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zqe zqeVar = (zqe) obj;
        int zza = zqeVar.zza();
        int c = zqe.c((byte) 96);
        if (c != zza) {
            return c - zqeVar.zza();
        }
        String str = ((oqe) zqeVar).a;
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
        if (obj == null || oqe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((oqe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zqe.c((byte) 96)), this.a});
    }

    public final String toString() {
        return z00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // zqe
    public final int zza() {
        return zqe.c((byte) 96);
    }
}
