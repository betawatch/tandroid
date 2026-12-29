// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pkh extends nlh {
    public final long a;

    public pkh(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        nlh nlhVar = (nlh) obj;
        if (zza() != nlhVar.zza()) {
            return zza() - nlhVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((pkh) nlhVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && pkh.class == obj.getClass() && this.a == ((pkh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // nlh
    public final int zza() {
        return nlh.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
