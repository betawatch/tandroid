// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kpe extends are {
    public final boolean a;

    public kpe(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        are areVar = (are) obj;
        int zza = areVar.zza();
        int c = are.c((byte) -32);
        if (c != zza) {
            return c - areVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((kpe) areVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kpe.class == obj.getClass() && this.a == ((kpe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(are.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // are
    public final int zza() {
        return are.c((byte) -32);
    }
}
