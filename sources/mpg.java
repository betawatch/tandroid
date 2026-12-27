// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mpg extends xpg {
    public final String a;

    public mpg(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        xpg xpgVar = (xpg) obj;
        int zza = xpgVar.zza();
        int c = xpg.c((byte) 96);
        if (c != zza) {
            return c - xpgVar.zza();
        }
        String str = ((mpg) xpgVar).a;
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
        if (obj == null || mpg.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mpg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpg.c((byte) 96)), this.a});
    }

    public final String toString() {
        return w50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // xpg
    public final int zza() {
        return xpg.c((byte) 96);
    }
}
