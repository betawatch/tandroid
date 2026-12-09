// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pse extends nte {
    public final long a;

    public pse(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        nte nteVar = (nte) obj;
        if (zza() != nteVar.zza()) {
            return zza() - nteVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((pse) nteVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && pse.class == obj.getClass() && this.a == ((pse) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // nte
    public final int zza() {
        return nte.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
