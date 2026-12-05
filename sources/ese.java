// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ese extends pse {
    public final String a;

    public ese(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        pse pseVar = (pse) obj;
        int zza = pseVar.zza();
        int c = pse.c((byte) 96);
        if (c != zza) {
            return c - pseVar.zza();
        }
        String str = ((ese) pseVar).a;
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
        if (obj == null || ese.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ese) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(pse.c((byte) 96)), this.a});
    }

    public final String toString() {
        return a10.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // pse
    public final int zza() {
        return pse.c((byte) 96);
    }
}
