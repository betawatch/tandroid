// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class brg extends mrg {
    public final String a;

    public brg(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mrg mrgVar = (mrg) obj;
        int zza = mrgVar.zza();
        int c = mrg.c((byte) 96);
        if (c != zza) {
            return c - mrgVar.zza();
        }
        String str = ((brg) mrgVar).a;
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
        if (obj == null || brg.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((brg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mrg.c((byte) 96)), this.a});
    }

    public final String toString() {
        return w50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // mrg
    public final int zza() {
        return mrg.c((byte) 96);
    }
}
