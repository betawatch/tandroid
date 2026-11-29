// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cme extends sne {
    public final boolean a;

    public cme(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        sne sneVar = (sne) obj;
        int zza = sneVar.zza();
        int c = sne.c((byte) -32);
        if (c != zza) {
            return c - sneVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((cme) sneVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && cme.class == obj.getClass() && this.a == ((cme) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(sne.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // sne
    public final int zza() {
        return sne.c((byte) -32);
    }
}
