// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mue extends kve {
    public final long a;

    public mue(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        kve kveVar = (kve) obj;
        if (zza() != kveVar.zza()) {
            return zza() - kveVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((mue) kveVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && mue.class == obj.getClass() && this.a == ((mue) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // kve
    public final int zza() {
        return kve.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
