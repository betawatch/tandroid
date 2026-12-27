// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oqg extends mrg {
    public final long a;

    public oqg(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mrg mrgVar = (mrg) obj;
        if (zza() != mrgVar.zza()) {
            return zza() - mrgVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((oqg) mrgVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && oqg.class == obj.getClass() && this.a == ((oqg) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // mrg
    public final int zza() {
        return mrg.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
