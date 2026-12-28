// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dgh extends thh {
    public final boolean a;

    public dgh(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        thh thhVar = (thh) obj;
        int zza = thhVar.zza();
        int c = thh.c((byte) -32);
        if (c != zza) {
            return c - thhVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((dgh) thhVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && dgh.class == obj.getClass() && this.a == ((dgh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(thh.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // thh
    public final int zza() {
        return thh.c((byte) -32);
    }
}
