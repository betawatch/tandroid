// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kue extends ive {
    public final long a;

    public kue(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ive iveVar = (ive) obj;
        if (zza() != iveVar.zza()) {
            return zza() - iveVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((kue) iveVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kue.class == obj.getClass() && this.a == ((kue) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // ive
    public final int zza() {
        return ive.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
