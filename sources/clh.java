// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class clh extends nlh {
    public final String a;

    public clh(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        nlh nlhVar = (nlh) obj;
        int zza = nlhVar.zza();
        int c = nlh.c((byte) 96);
        if (c != zza) {
            return c - nlhVar.zza();
        }
        String str = ((clh) nlhVar).a;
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
        if (obj == null || clh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((clh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nlh.c((byte) 96)), this.a});
    }

    public final String toString() {
        return h50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // nlh
    public final int zza() {
        return nlh.c((byte) 96);
    }
}
