// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ere extends use {
    public final boolean a;

    public ere(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        use useVar = (use) obj;
        int zza = useVar.zza();
        int c = use.c((byte) -32);
        if (c != zza) {
            return c - useVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((ere) useVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ere.class == obj.getClass() && this.a == ((ere) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(use.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // use
    public final int zza() {
        return use.c((byte) -32);
    }
}
