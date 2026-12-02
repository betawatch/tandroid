// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class d1f {
    public final t0f a;
    public final Integer b;

    public /* synthetic */ d1f(xhb xhbVar) {
        this.a = (t0f) xhbVar.b;
        this.b = (Integer) xhbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d1f)) {
            return false;
        }
        d1f d1fVar = (d1f) obj;
        return s0f.a(this.a, d1fVar.a) && s0f.a(this.b, d1fVar.b) && s0f.a(null, null) && s0f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
