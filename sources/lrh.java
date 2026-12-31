// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lrh extends bth {
    public final boolean a;

    public lrh(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bth bthVar = (bth) obj;
        int zza = bthVar.zza();
        int c = bth.c((byte) -32);
        if (c != zza) {
            return c - bthVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((lrh) bthVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && lrh.class == obj.getClass() && this.a == ((lrh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bth.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // bth
    public final int zza() {
        return bth.c((byte) -32);
    }
}
