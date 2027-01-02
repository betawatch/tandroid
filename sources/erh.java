// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class erh extends ush {
    public final boolean a;

    public erh(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ush ushVar = (ush) obj;
        int zza = ushVar.zza();
        int c = ush.c((byte) -32);
        if (c != zza) {
            return c - ushVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((erh) ushVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && erh.class == obj.getClass() && this.a == ((erh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ush.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // ush
    public final int zza() {
        return ush.c((byte) -32);
    }
}
