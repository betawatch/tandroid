// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class g4f {
    public final w3f a;
    public final Integer b;

    public /* synthetic */ g4f(sxa sxaVar) {
        this.a = (w3f) sxaVar.b;
        this.b = (Integer) sxaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g4f)) {
            return false;
        }
        g4f g4fVar = (g4f) obj;
        return d4f.a(this.a, g4fVar.a) && d4f.a(this.b, g4fVar.b) && d4f.a(null, null) && d4f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
