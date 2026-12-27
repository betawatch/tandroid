// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hog extends xpg {
    public final boolean a;

    public hog(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        xpg xpgVar = (xpg) obj;
        int zza = xpgVar.zza();
        int c = xpg.c((byte) -32);
        if (c != zza) {
            return c - xpgVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((hog) xpgVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hog.class == obj.getClass() && this.a == ((hog) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpg.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // xpg
    public final int zza() {
        return xpg.c((byte) -32);
    }
}
