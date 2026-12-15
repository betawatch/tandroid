// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oue extends mve {
    public final long a;

    public oue(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mve mveVar = (mve) obj;
        if (zza() != mveVar.zza()) {
            return zza() - mveVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((oue) mveVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && oue.class == obj.getClass() && this.a == ((oue) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // mve
    public final int zza() {
        return mve.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
