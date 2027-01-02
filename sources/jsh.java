// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jsh extends ush {
    public final String a;

    public jsh(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ush ushVar = (ush) obj;
        int zza = ushVar.zza();
        int c = ush.c((byte) 96);
        if (c != zza) {
            return c - ushVar.zza();
        }
        String str = ((jsh) ushVar).a;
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
        if (obj == null || jsh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jsh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ush.c((byte) 96)), this.a});
    }

    public final String toString() {
        return b50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // ush
    public final int zza() {
        return ush.c((byte) 96);
    }
}
