// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rre extends pse {
    public final long a;

    public rre(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        pse pseVar = (pse) obj;
        if (zza() != pseVar.zza()) {
            return zza() - pseVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((rre) pseVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && rre.class == obj.getClass() && this.a == ((rre) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // pse
    public final int zza() {
        return pse.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
