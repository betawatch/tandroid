// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pre extends fte {
    public final boolean a;

    public pre(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        fte fteVar = (fte) obj;
        int zza = fteVar.zza();
        int c = fte.c((byte) -32);
        if (c != zza) {
            return c - fteVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((pre) fteVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && pre.class == obj.getClass() && this.a == ((pre) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(fte.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // fte
    public final int zza() {
        return fte.c((byte) -32);
    }
}
