// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qle extends gne {
    public final boolean a;

    public qle(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        gne gneVar = (gne) obj;
        int zza = gneVar.zza();
        int c = gne.c((byte) -32);
        if (c != zza) {
            return c - gneVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((qle) gneVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qle.class == obj.getClass() && this.a == ((qle) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(gne.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // gne
    public final int zza() {
        return gne.c((byte) -32);
    }
}
