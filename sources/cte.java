// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cte extends nte {
    public final String a;

    public cte(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        nte nteVar = (nte) obj;
        int zza = nteVar.zza();
        int c = nte.c((byte) 96);
        if (c != zza) {
            return c - nteVar.zza();
        }
        String str = ((cte) nteVar).a;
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
        if (obj == null || cte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nte.c((byte) 96)), this.a});
    }

    public final String toString() {
        return k10.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // nte
    public final int zza() {
        return nte.c((byte) 96);
    }
}
