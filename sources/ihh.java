// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ihh extends thh {
    public final String a;

    public ihh(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        thh thhVar = (thh) obj;
        int zza = thhVar.zza();
        int c = thh.c((byte) 96);
        if (c != zza) {
            return c - thhVar.zza();
        }
        String str = ((ihh) thhVar).a;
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
        if (obj == null || ihh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ihh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(thh.c((byte) 96)), this.a});
    }

    public final String toString() {
        return h50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // thh
    public final int zza() {
        return thh.c((byte) 96);
    }
}
