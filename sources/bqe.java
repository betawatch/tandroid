// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bqe extends zqe {
    public final long a;

    public bqe(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zqe zqeVar = (zqe) obj;
        if (zza() != zqeVar.zza()) {
            return zza() - zqeVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((bqe) zqeVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && bqe.class == obj.getClass() && this.a == ((bqe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // zqe
    public final int zza() {
        return zqe.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
