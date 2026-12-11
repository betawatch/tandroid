// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class use extends fte {
    public final String a;

    public use(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        fte fteVar = (fte) obj;
        int zza = fteVar.zza();
        int c = fte.c((byte) 96);
        if (c != zza) {
            return c - fteVar.zza();
        }
        String str = ((use) fteVar).a;
        int length = str.length();
        String str2 = this.a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || use.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((use) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(fte.c((byte) 96)), this.a});
    }

    public final String toString() {
        return j10.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // fte
    public final int zza() {
        return fte.c((byte) 96);
    }
}
