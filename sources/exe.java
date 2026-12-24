// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class exe extends uye {
    public final boolean a;

    public exe(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        uye uyeVar = (uye) obj;
        int zza = uyeVar.zza();
        int c = uye.c((byte) -32);
        if (c != zza) {
            return c - uyeVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((exe) uyeVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && exe.class == obj.getClass() && this.a == ((exe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(uye.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // uye
    public final int zza() {
        return uye.c((byte) -32);
    }
}
