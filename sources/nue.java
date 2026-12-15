// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nue extends yue {
    public final String a;

    public nue(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        yue yueVar = (yue) obj;
        int zza = yueVar.zza();
        int c = yue.c((byte) 96);
        if (c != zza) {
            return c - yueVar.zza();
        }
        String str = ((nue) yueVar).a;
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
        if (obj == null || nue.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((nue) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yue.c((byte) 96)), this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("\""), this.a, "\"");
    }

    @Override // yue
    public final int zza() {
        return yue.c((byte) 96);
    }
}
