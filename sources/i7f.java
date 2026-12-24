// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i7f extends g8f {
    public final long a;

    public i7f(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        g8f g8fVar = (g8f) obj;
        if (zza() != g8fVar.zza()) {
            return zza() - g8fVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((i7f) g8fVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && i7f.class == obj.getClass() && this.a == ((i7f) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // g8f
    public final int zza() {
        return g8f.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
