// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class a2f {
    public final q1f a;
    public final Integer b;

    public /* synthetic */ a2f(jpb jpbVar) {
        this.a = (q1f) jpbVar.b;
        this.b = (Integer) jpbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a2f)) {
            return false;
        }
        a2f a2fVar = (a2f) obj;
        return p1f.a(this.a, a2fVar.a) && p1f.a(this.b, a2fVar.b) && p1f.a(null, null) && p1f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
