// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ute extends kve {
    public final boolean a;

    public ute(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        kve kveVar = (kve) obj;
        int zza = kveVar.zza();
        int c = kve.c((byte) -32);
        if (c != zza) {
            return c - kveVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((ute) kveVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ute.class == obj.getClass() && this.a == ((ute) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(kve.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // kve
    public final int zza() {
        return kve.c((byte) -32);
    }
}
