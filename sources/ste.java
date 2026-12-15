// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ste extends ive {
    public final boolean a;

    public ste(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ive iveVar = (ive) obj;
        int zza = iveVar.zza();
        int c = ive.c((byte) -32);
        if (c != zza) {
            return c - iveVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((ste) iveVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ste.class == obj.getClass() && this.a == ((ste) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ive.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // ive
    public final int zza() {
        return ive.c((byte) -32);
    }
}
