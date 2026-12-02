// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class cqe extends are {
    public final long a;

    public cqe(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        are areVar = (are) obj;
        if (zza() != areVar.zza()) {
            return zza() - areVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((cqe) areVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && cqe.class == obj.getClass() && this.a == ((cqe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // are
    public final int zza() {
        return are.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
