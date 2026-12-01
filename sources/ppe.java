// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ppe extends aqe {
    public final String a;

    public ppe(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        aqe aqeVar = (aqe) obj;
        int zza = aqeVar.zza();
        int c = aqe.c((byte) 96);
        if (c != zza) {
            return c - aqeVar.zza();
        }
        String str = ((ppe) aqeVar).a;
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
        if (obj == null || ppe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ppe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(aqe.c((byte) 96)), this.a});
    }

    public final String toString() {
        return m00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // aqe
    public final int zza() {
        return aqe.c((byte) 96);
    }
}
