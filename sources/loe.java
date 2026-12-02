// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class loe extends bqe {
    public final boolean a;

    public loe(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bqe bqeVar = (bqe) obj;
        int zza = bqeVar.zza();
        int c = bqe.c((byte) -32);
        if (c != zza) {
            return c - bqeVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((loe) bqeVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && loe.class == obj.getClass() && this.a == ((loe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bqe.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // bqe
    public final int zza() {
        return bqe.c((byte) -32);
    }
}
