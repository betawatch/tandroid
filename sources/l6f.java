// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class l6f {
    public final b6f a;
    public final Integer b;

    public /* synthetic */ l6f(fza fzaVar) {
        this.a = (b6f) fzaVar.b;
        this.b = (Integer) fzaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l6f)) {
            return false;
        }
        l6f l6fVar = (l6f) obj;
        return j6f.a(this.a, l6fVar.a) && j6f.a(this.b, l6fVar.b) && j6f.a(null, null) && j6f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
