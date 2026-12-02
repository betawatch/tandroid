// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qpe extends bqe {
    public final String a;

    public qpe(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bqe bqeVar = (bqe) obj;
        int zza = bqeVar.zza();
        int c = bqe.c((byte) 96);
        if (c != zza) {
            return c - bqeVar.zza();
        }
        String str = ((qpe) bqeVar).a;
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
        if (obj == null || qpe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qpe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bqe.c((byte) 96)), this.a});
    }

    public final String toString() {
        return m00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // bqe
    public final int zza() {
        return bqe.c((byte) 96);
    }
}
