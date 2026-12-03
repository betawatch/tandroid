// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class k0e {
    public final f4f a;
    public final Boolean b;
    public final s8f c;

    public /* synthetic */ k0e(myd mydVar) {
        this.a = (f4f) mydVar.b;
        this.b = (Boolean) mydVar.c;
        this.c = (s8f) mydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0e)) {
            return false;
        }
        k0e k0eVar = (k0e) obj;
        return p1f.a(this.a, k0eVar.a) && p1f.a(this.b, k0eVar.b) && p1f.a(null, null) && p1f.a(this.c, k0eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
