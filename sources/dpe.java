// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dpe extends bqe {
    public final long a;

    public dpe(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bqe bqeVar = (bqe) obj;
        if (zza() != bqeVar.zza()) {
            return zza() - bqeVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((dpe) bqeVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && dpe.class == obj.getClass() && this.a == ((dpe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // bqe
    public final int zza() {
        return bqe.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
