// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dsh extends bth {
    public final long a;

    public dsh(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bth bthVar = (bth) obj;
        if (zza() != bthVar.zza()) {
            return zza() - bthVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((dsh) bthVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && dsh.class == obj.getClass() && this.a == ((dsh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // bth
    public final int zza() {
        return bth.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
