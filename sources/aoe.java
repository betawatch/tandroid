// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class aoe extends yoe {
    public final long a;

    public aoe(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        yoe yoeVar = (yoe) obj;
        if (zza() != yoeVar.zza()) {
            return zza() - yoeVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((aoe) yoeVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && aoe.class == obj.getClass() && this.a == ((aoe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // yoe
    public final int zza() {
        return yoe.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
