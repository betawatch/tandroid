// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cpe extends aqe {
    public final long a;

    public cpe(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        aqe aqeVar = (aqe) obj;
        if (zza() != aqeVar.zza()) {
            return zza() - aqeVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((cpe) aqeVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && cpe.class == obj.getClass() && this.a == ((cpe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // aqe
    public final int zza() {
        return aqe.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
