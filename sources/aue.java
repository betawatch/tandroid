// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class aue extends yue {
    public final long a;

    public aue(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        yue yueVar = (yue) obj;
        if (zza() != yueVar.zza()) {
            return zza() - yueVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((aue) yueVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && aue.class == obj.getClass() && this.a == ((aue) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // yue
    public final int zza() {
        return yue.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
