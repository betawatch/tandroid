// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ime extends gne {
    public final long a;

    public ime(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        gne gneVar = (gne) obj;
        if (zza() != gneVar.zza()) {
            return zza() - gneVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((ime) gneVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ime.class == obj.getClass() && this.a == ((ime) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // gne
    public final int zza() {
        return gne.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
