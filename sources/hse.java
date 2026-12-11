// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hse extends fte {
    public final long a;

    public hse(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        fte fteVar = (fte) obj;
        if (zza() != fteVar.zza()) {
            return zza() - fteVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((hse) fteVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hse.class == obj.getClass() && this.a == ((hse) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // fte
    public final int zza() {
        return fte.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
