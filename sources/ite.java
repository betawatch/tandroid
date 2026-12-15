// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ite extends yue {
    public final boolean a;

    public ite(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        yue yueVar = (yue) obj;
        int zza = yueVar.zza();
        int c = yue.c((byte) -32);
        if (c != zza) {
            return c - yueVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((ite) yueVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ite.class == obj.getClass() && this.a == ((ite) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yue.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // yue
    public final int zza() {
        return yue.c((byte) -32);
    }
}
