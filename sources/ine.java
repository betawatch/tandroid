// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ine extends yoe {
    public final boolean a;

    public ine(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        yoe yoeVar = (yoe) obj;
        int zza = yoeVar.zza();
        int c = yoe.c((byte) -32);
        if (c != zza) {
            return c - yoeVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((ine) yoeVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ine.class == obj.getClass() && this.a == ((ine) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yoe.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // yoe
    public final int zza() {
        return yoe.c((byte) -32);
    }
}
