// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ume extends sne {
    public final long a;

    public ume(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        sne sneVar = (sne) obj;
        if (zza() != sneVar.zza()) {
            return zza() - sneVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((ume) sneVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ume.class == obj.getClass() && this.a == ((ume) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // sne
    public final int zza() {
        return sne.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
