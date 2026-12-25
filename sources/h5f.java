// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h5f extends x6f {
    public final boolean a;

    public h5f(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        x6f x6fVar = (x6f) obj;
        int zza = x6fVar.zza();
        int c = x6f.c((byte) -32);
        if (c != zza) {
            return c - x6fVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((h5f) x6fVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && h5f.class == obj.getClass() && this.a == ((h5f) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(x6f.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // x6f
    public final int zza() {
        return x6f.c((byte) -32);
    }
}
